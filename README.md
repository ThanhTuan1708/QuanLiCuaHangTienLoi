# Phần mềm quản lý cửa hàng tiện lợi (Java Swing + SQL Server)

## Chạy chương trình

1. Tạo CSDL: chạy `src/data/SQLQuery_1 (1).sql` trong SQL Server Management Studio
   (script sẽ **xóa và tạo lại** database `QuanLyCuaHangTienLoi`).
2. Cấu hình kết nối (không bắt buộc): sao chép `db.properties.example` thành `db.properties`
   rồi sửa `db.url`, `db.user`, `db.password`. Có thể ghi đè bằng `-Ddb.url=...` khi chạy.
3. Mở project bằng Eclipse (JavaSE-21, đã khai báo `library/sqljdbc42.jar`) và chạy `ui.Application`.
   Thư mục làm việc phải là thư mục gốc project.

## Đăng nhập

- Quản lý: `admin` / `admin`
- Nhân viên: mã `NVxxx` và mật khẩu trong bảng `NhanVien` (dữ liệu mẫu: `NV001` / `nvpass1`, ...)

## Ghi chú nghiệp vụ

- Mỗi lần thanh toán tạo **một** hóa đơn; mã hóa đơn `HDxxx` được sinh tự động.
- Khách hàng được cộng **1 điểm tích lũy cho mỗi 10.000 VNĐ** của hóa đơn. Có thể thanh toán cho khách lẻ (không tích điểm).
- Hóa đơn xuất ra file `hoadon/HoaDon<mã HĐ>.txt` trong thư mục project.
- Sản phẩm / nhân viên đã có trong hóa đơn thì không xóa được, để giữ đúng lịch sử doanh thu.
