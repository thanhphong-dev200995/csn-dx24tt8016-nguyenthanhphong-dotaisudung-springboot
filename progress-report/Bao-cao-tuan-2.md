# BÁO CÁO TIẾN ĐỘ ĐỒ ÁN CƠ SỞ NGÀNH - TUẦN 2

- **Sinh viên thực hiện:** Nguyễn Thanh Phong
- **MSSV:** 170124200
- **Lớp:** DX24TT8016
- **Đề tài:** Website quản lý đồ tái sử dụng trong trường học (Java Spring Boot & MySQL)
- **Giảng viên hướng dẫn:** TS. Nguyễn Nhứt Lam

## 1. Nội dung công việc đã thực hiện
- Hoàn thiện chức năng đăng ký đồ quyên góp mới (`/them-moi`) và lưu trực tiếp vào bảng `vat_pham` trong MySQL.
- Bổ sung trường thông tin Mã số sinh viên (`ma_so_sinh_vien`) vào thực thể `VatPham` và cơ sở dữ liệu.
- Xây dựng hoàn chỉnh chức năng cập nhật thông tin vật phẩm theo mã định danh (`/sua/{id}`) và xóa vật phẩm (`/xoa/{id}`).
- Soạn thảo nội dung phần Mở đầu, Chương 1 (Tổng quan) và Chương 2 (Cơ sở lý thuyết) của quyển báo cáo.

## 2. Khó khăn gặp phải & Hướng giải quyết
- **Khó khăn:** Đồng bộ dữ liệu cũ lên biểu mẫu chỉnh sửa (`/sua/{id}`) và xử lý hiển thị khi danh sách vật phẩm trống.
- **Hướng giải quyết:** Sử dụng `th:object` và `th:field` của Thymeleaf để ánh xạ thuộc tính đối tượng, đồng thời bổ sung điều kiện `th:if="${#lists.isEmpty(...)}"` hiển thị thông báo thân thiện trên giao diện.

## 3. Kế hoạch công việc tuần tiếp theo
- Kiểm thử toàn bộ các chức năng thêm, xem, sửa, xóa và đối chiếu dữ liệu thực tế trên MySQL Workbench.
- Chụp ảnh giao diện thực tế và hoàn thiện nội dung Chương 3, Chương 4 của báo cáo.
