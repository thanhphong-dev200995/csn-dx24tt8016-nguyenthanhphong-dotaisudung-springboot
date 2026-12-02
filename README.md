# ĐỒ ÁN CƠ SỞ NGÀNH: WEBSITE QUẢN LÝ ĐỒ TÁI SỬ DỤNG TRONG TRƯỜNG HỌC

## 1. Thông tin sinh viên thực hiện
- **Đơn vị:** Trường Đại học Trà Vinh — Trường Kỹ thuật và Công nghệ — Khoa Công nghệ Thông tin
- **Họ và tên:** Nguyễn Thanh Phong
- **Mã số sinh viên:** 170124200
- **Lớp:** DX24TT8016
- **Email:** nguyenthanhphong170124200@gmail.com
- **Số điện thoại:** 0373964869
- **Giảng viên hướng dẫn:** TS. Nguyễn Nhứt Lam

## 2. Giới thiệu đề tài
Hệ thống **Website Quản lý Đồ tái sử dụng trong trường học** được xây dựng nhằm kết nối sinh viên, giảng viên có nhu cầu quyên góp, chia sẻ và tìm kiếm các vật phẩm, giáo trình, dụng cụ học tập cũ còn sử dụng tốt trong khuôn viên trường học, góp phần tiết kiệm chi phí và bảo vệ môi trường xanh.

### Các chức năng chính:
- **Xem danh sách (`/danh-sach`):** Hiển thị toàn bộ danh mục vật phẩm tái sử dụng đang có sẵn kèm thông tin chi tiết.
- **Đăng ký đồ mới (`/them-moi`):** Tiếp nhận thông tin vật phẩm quyên góp mới (tên vật phẩm, danh mục, tình trạng, MSSV, người quyên góp).
- **Cập nhật thông tin (`/sua/{id}`):** Chỉnh sửa và cập nhật lại tình trạng vật phẩm theo mã định danh.
- **Xóa vật phẩm (`/xoa/{id}`):** Gỡ bỏ các vật phẩm đã hoàn tất trao tặng khỏi danh sách quản lý.

## 3. Công nghệ sử dụng
- **Backend:** Java 17+, Spring Boot 3.x (Spring MVC, Spring Data JPA)
- **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap
- **Cơ sở dữ liệu:** MySQL 8.0 (`quanlydotaisudung`)

## 4. Cấu trúc thư mục Repository
- `setup/`: Chứa kịch bản khởi tạo cơ sở dữ liệu (`quanlydotaisudung.sql`) và tài liệu hướng dẫn cài đặt môi trường (`HUONG_DAN_CAI_DAT.md`).
- `scr/`: Chứa toàn bộ mã nguồn (source code) của dự án Java Spring Boot.
- `progress-report/`: Chứa các báo cáo tiến độ thực hiện đồ án hàng tuần.
- `thesis/`: Chứa quyển báo cáo đồ án định dạng Word (`doc/`), PDF (`pdf/`) và bài trình chiếu bảo vệ (`abs/`).

## 5. Hướng dẫn chạy nhanh
1. Chạy tệp `setup/quanlydotaisudung.sql` trong **MySQL Workbench** để tạo CSDL `quanlydotaisudung` và bảng `vat_pham`.
2. Mở dự án trong thư mục `scr/` bằng **IntelliJ IDEA**, kiểm tra cấu hình kết nối MySQL trong `src/main/resources/application.properties` (`username: root`, `password: 200995`).
3. Khởi chạy ứng dụng Spring Boot và truy cập trình duyệt tại địa chỉ: `http://localhost:8080/danh-sach`.
