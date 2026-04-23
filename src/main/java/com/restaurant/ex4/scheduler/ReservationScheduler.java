package com.restaurant.ex4.scheduler;

import com.restaurant.ex4.service.CartService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReservationScheduler {
    private final CartService cartService;

    public ReservationScheduler(CartService cartService) {
        this.cartService = cartService;
    }

    @Scheduled(fixedRate = 60000)
    public void checkExpiredReservations() {
        cartService.releaseExpiredReservations();
    }
}
