-- Kịch bản khởi tạo Cơ sở dữ liệu Đồ án Cơ sở ngành
-- Đề tài: Website Quản lý Đồ tái sử dụng trong trường học
-- Sinh viên: Nguyễn Thanh Phong - MSSV: 170124200 - Lớp: DX24TT8016

CREATE DATABASE IF NOT EXISTS quanlydotaisudung 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE quanlydotaisudung;

DROP TABLE IF EXISTS vat_pham;

CREATE TABLE vat_pham (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten VARCHAR(255) NOT NULL,
    danh_muc VARCHAR(100) NOT NULL,
    tinh_trang VARCHAR(100) NOT NULL,
    ma_so_sinh_vien VARCHAR(50) NOT NULL,
    nguoi_quyen_gop VARCHAR(150) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Dữ liệu mẫu kiểm thử hệ thống
INSERT INTO vat_pham (ten, danh_muc, tinh_trang, ma_so_sinh_vien, nguoi_quyen_gop) VALUES
('Giáo trình Lập trình C++', 'Sách vở / Giáo trình', 'Còn mới 90%', '170124200', 'Nguyễn Thanh Phong'),
('Bàn phím máy tính cũ', 'Thiết bị điện tử', 'Hoạt động tốt', '170124201', 'Nguyễn Trung Dũng'),
('Giường ngủ ký túc xá', 'Đồ dùng ký túc xá', 'Mới 90%', 'B21DX12345', 'Nguyễn Hùng Cường');
