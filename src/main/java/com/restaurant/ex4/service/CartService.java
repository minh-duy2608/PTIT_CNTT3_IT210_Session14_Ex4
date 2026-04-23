package com.restaurant.ex4.service;

import com.restaurant.ex4.entity.Reservation;
import com.restaurant.ex4.entity.Stock;
import com.restaurant.ex4.repository.ReservationRepository;
import com.restaurant.ex4.repository.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CartService {
    private final StockRepository stockRepo;
    private final ReservationRepository reservationRepo;

    public CartService(StockRepository stockRepo, ReservationRepository reservationRepo) {
        this.stockRepo = stockRepo;
        this.reservationRepo = reservationRepo;
    }

    @Transactional
    public String checkout(Long productId, String customerName, int quantity) {
        try {
            Stock stock = stockRepo.findById(productId);
            if (stock.getQuantity() < quantity) {
                return "Hết hàng";
            }
            stockRepo.updateQuantity(productId, stock.getQuantity() - quantity, stock.getVersion());

            Reservation r = new Reservation();
            r.setProductId(productId);
            r.setCustomerName(customerName);
            r.setQuantity(quantity);
            r.setExpiryTime(LocalDateTime.now().plusMinutes(15));
            reservationRepo.save(r);

            return "Đặt hàng tạm thành công, vui lòng thanh toán trong 15 phút";
        } catch (Exception e) {
            return "Có lỗi xảy ra, vui lòng thử lại";
        }
    }

    @Transactional
    public void releaseExpiredReservations() {
        List<Reservation> expired = reservationRepo.findExpired(LocalDateTime.now());
        for (Reservation r : expired) {
            try {
                Stock stock = stockRepo.findById(r.getProductId());
                stockRepo.updateQuantity(r.getProductId(), stock.getQuantity() + r.getQuantity(), stock.getVersion());
                reservationRepo.delete(r.getId());
            } catch (Exception e) {
                System.out.println("Lỗi khi hoàn kho: " + e.getMessage());
            }
        }
    }
}
