CREATE DATABASE IF NOT EXISTS `quanlydotaisudung` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */;
USE `quanlydotaisudung`;

DROP TABLE IF EXISTS `vat_pham`;
CREATE TABLE `vat_pham` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `danh_muc` varchar(255) DEFAULT NULL,
  `nguoi_quyen_gop` varchar(255) DEFAULT NULL,
  `ten` varchar(255) DEFAULT NULL,
  `tinh_trang` varchar(255) DEFAULT NULL,
  `ma_so_sinh_vien` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `vat_pham` (`id`, `danh_muc`, `nguoi_quyen_gop`, `ten`, `tinh_trang`, `ma_so_sinh_vien`) VALUES 
(1, 'Thiết bị điện tử', 'Nguyễn Ngọc Anh', 'Điện thoại', 'Mới 90%', 'bd12345'),
(2, 'Thiết bị điện tử', 'Nguyễn Thị Ngọc', 'Laptop', 'Mới 99%', 'bc12345');
