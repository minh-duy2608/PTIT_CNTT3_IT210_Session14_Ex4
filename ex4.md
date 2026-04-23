Phần 1: Phân tích & Đề xuất

I/O của hệ thống

> Input:
>
> Khách hàng thêm sản phẩm vào giỏ hàng.
>
> Thực hiện thao tác "Checkout" → hệ thống cần giữ số lượng sản phẩm trong kho.
>
> Output
>
> Nếu thanh toán thành công trong 15 phút → trừ kho vĩnh viễn.
>
> Nếu quá 15 phút không thanh toán hoặc hủy đơn → hoàn kho.

Giải pháp 1: Transaction + Trạng thái Pending

- Khi checkout → tạo đơn hàng với trạng thái PENDING.

- Trừ kho ngay trong transaction ngắn hạn.

- Nếu thanh toán thành công trong 15 phút → chuyển trạng thái COMPLETED, giữ nguyên số lượng đã trừ.

- Nếu quá hạn hoặc hủy → chuyển trạng thái CANCELLED, cộng lại số lượng vào kho.

Ưu điểm: đơn giản, dễ hiểu. Nhược điểm: cần cơ chế dọn dẹp đơn pending quá hạn.

Giải pháp 2: Scheduled Task / Interceptor

- Khi checkout → tạo record Reservation với thời gian hết hạn (now + 15 phút).

- Không trừ kho ngay, chỉ đánh dấu "đang giữ".

- Một Scheduled Task chạy định kỳ quét các reservation quá hạn → tự động hoàn kho.

- Nếu thanh toán thành công trước khi hết hạn → convert reservation thành order chính thức và trừ kho.

Ưu điểm: tránh transaction dài, không deadlock. Nhược điểm: phức tạp hơn, cần quản lý scheduler.

Phần 2: So sánh

| Tiêu chí           | Giải pháp 1: Transaction + Pending | Giải pháp 2: Scheduled Task / Interceptor                      |
|--------------------|------------------------------------|----------------------------------------------------------------|
| Tốc độ xử lý       | Nhanh, đơn giản                    | Nhanh, nhưng phụ thuộc scheduler                               |
| Độ an toàn dữ liệu | Cao, nhờ transaction               | Cao, nhưng cần xử lý edge case (xóa sản phẩm, session timeout) |
| Tài nguyên bộ nhớ  | Ít tốn, chỉ lưu trạng thái đơn     | Tốn hơn vì phải lưu reservation + chạy scheduler               |
| Bảo trì code       | Dễ bảo trì, logic rõ ràng          | Phức tạp hơn, cần quản lý scheduler và interceptor             |

Trong bối cảnh thương mại điện tử nhiều người dùng, Giải pháp 2 (Scheduled Task) phù hợp hơn vì tránh transaction dài, dễ mở rộng khi hệ thống có lượng truy cập lớn.

Phần 3: Thiết kế và Triển khai

Thiết kế các bước

[Khách hàng Checkout]
|
v
[Tạo Reservation với expiry=15']
|
+--> [Thanh toán thành công trước 15'] --> [Tạo Order] --> [Trừ kho vĩnh viễn]
|
+--> [Khách hàng hủy] --> [Xóa Reservation] --> [Hoàn kho]
|
+--> [Scheduled Task quét quá hạn]
|
v
[Reservation hết hạn] --> [Hoàn kho] --> [Xóa Reservation]
