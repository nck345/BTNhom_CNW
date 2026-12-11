-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th12 05, 2026 lúc 07:50 AM
-- Phiên bản máy phục vụ: 10.4.32-MariaDB
-- Phiên bản PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `hoian_db`
--
CREATE DATABASE IF NOT EXISTS `hoian_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `hoian_db`;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `categories`
--

CREATE TABLE IF NOT EXISTS `categories` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `type` varchar(20) NOT NULL,
  `description` varchar(255) NOT NULL DEFAULT '',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `categories`
--

INSERT INTO `categories` (`id`, `name`, `type`, `description`) VALUES
(1, 'Nhà cổ và Hội quán', 'place', 'Các công trình kiến trúc cổ tiêu biểu tại khu phố cổ'),
(2, 'Chùa và Đình', 'place', 'Công trình tín ngưỡng và biểu tượng giao thoa văn hóa'),
(3, 'Làng nghề truyền thống', 'culture', 'Làng gốm, làng mộc và làng rau lâu đời quanh Hội An'),
(4, 'Văn hóa và Lễ hội', 'culture', 'Các sinh hoạt văn hóa dân gian và lễ hội đêm rằm'),
(5, 'Ẩm thực phố cổ', 'culture', 'Các món ăn đặc trưng gắn với đời sống người dân Hội An'),
(6, 'test', 'place', 'ffff');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `culture_posts`
--

CREATE TABLE IF NOT EXISTS `culture_posts` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `cat_id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `summary` varchar(300) NOT NULL,
  `address` varchar(255) NOT NULL DEFAULT '',
  `image` varchar(255) NOT NULL DEFAULT '',
  `is_featured` tinyint(1) NOT NULL DEFAULT 0,
  `status` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `cat_id` (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `culture_posts`
--

INSERT INTO `culture_posts` (`id`, `cat_id`, `title`, `summary`, `address`, `image`, `is_featured`, `status`) VALUES
(1, 4, 'Đêm rằm phố cổ Hội An', 'Không gian thắp sáng bằng hàng nghìn chiếc đèn lồng thủ công dọc theo các tuyến phố đi bộ bên sông Hoài.', 'Khu phố cổ Hội An, Phường Minh An', 'assets/images/culture/dem-ram-hoi-an.jpg', 1, 1),
(2, 3, 'Làng gốm Thanh Hà', 'Làng nghề thủ công bên sông Thu Bồn nổi tiếng với sản phẩm gốm đất nung mộc mạc làm bằng bàn xoay tay.', 'Phường Thanh Hà, Thành phố Hội An', 'assets/images/culture/lang-gom-thanh-ha.svg', 1, 1),
(3, 5, 'Cao lầu phố cổ', 'Món sợi truyền thống ăn kèm thịt xá xíu, rau sống Trà Quế và bánh tráng giòn đặc trưng của Hội An.', 'Các tuyến phố Trần Phú, Phan Châu Trinh, Hội An', 'assets/images/culture/cao-lau-hoi-an.jpg', 1, 1),
(4, 3, 'Làng rau Trà Quế', 'Làng nghề trồng rau hữu cơ truyền thống nổi tiếng với hương vị thơm đặc trưng, kết hợp trải nghiệm làm nông cùng người dân địa phương.', 'Xã Cẩm Hà, Thành phố Hội An', 'assets/images/culture/lang-rau-tra-que.jpg', 0, 1),
(5, 5, 'Mỳ Quảng và Bánh mì Hội An', 'Hương vị ẩm thực dân dã đặc trưng với sợi mì mềm, nước dùng đậm đà và ổ bánh mì giòn thơm nổi tiếng phố cổ.', 'Đường Phan Châu Trinh và Trần Phú, Hội An', 'assets/images/culture/my-quang-banh-mi.jpg', 0, 1),
(6, 4, 'Hát bài chòi dân gian', 'Loại hình nghệ thuật diễn xướng dân gian truyền thống diễn ra vào mỗi tối tại khu vực bờ sông Hoài và vòng xoay An Hội.', 'Công viên Kazik và bờ sông Hoài, Hội An', 'assets/images/culture/hat-bai-choi.jpg', 0, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `contacts`
--

CREATE TABLE IF NOT EXISTS `contacts` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `subject` varchar(150) NOT NULL,
  `message` varchar(500) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 0,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `contacts`
--

INSERT INTO `contacts` (`id`, `user_id`, `full_name`, `email`, `subject`, `message`, `status`, `created_at`) VALUES
(1, 3, 'Trần Kim Lanh', 'lanh@hoian.local', 'Đề xuất thêm lịch trình buổi tối', 'Nên bổ sung thêm gợi ý tham quan chợ đêm Nguyễn Hoàng và thả hoa đăng trên sông Hoài.', 1, '2026-12-05 08:30:00'),
(2, 3, 'Trần Kim Lanh', 'lanh@hoian.local', 'Hỏi thông tin vé tham quan làng gốm', 'Xin hỏi giờ mở cửa mới nhất của Làng gốm Thanh Hà vào cuối tuần.', 0, '2026-12-06 09:15:00'),
(3, NULL, 'Nguyễn Minh Anh', 'minhanh@example.com', 'Góp ý hình ảnh ẩm thực', 'Trang văn hóa ẩm thực hiển thị rõ nét, mong nhóm bổ sung thêm địa chỉ các quán cao lầu lâu đời.', 0, '2026-12-07 14:20:00');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `favorites`
--

CREATE TABLE IF NOT EXISTS `favorites` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `place_id` int(11) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `uq_user_place` (`user_id`,`place_id`),
  KEY `place_id` (`place_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `favorites`
--

INSERT INTO `favorites` (`id`, `user_id`, `place_id`, `created_at`) VALUES
(1, 2, 1, '2026-12-05 10:00:00'),
(2, 3, 1, '2026-12-05 10:05:00'),
(3, 3, 2, '2026-12-05 10:10:00');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `places`
--

CREATE TABLE IF NOT EXISTS `places` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `cat_id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `summary` varchar(300) NOT NULL,
  `address` varchar(255) NOT NULL,
  `open_hours` varchar(100) NOT NULL DEFAULT '',
  `image` varchar(255) NOT NULL DEFAULT '',
  `is_featured` tinyint(1) NOT NULL DEFAULT 0,
  `status` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `cat_id` (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `places`
--

INSERT INTO `places` (`id`, `cat_id`, `title`, `summary`, `address`, `open_hours`, `image`, `is_featured`, `status`) VALUES
(1, 2, 'Chùa Cầu Hội An', 'Công trình cầu mái ngói bắc qua lạch nước nhỏ gắn liền với lịch sử giao thương thế kỷ 17 tại phố cổ.', 'Đầu đường Nguyễn Thị Minh Khai, Phường Minh An, Hội An', '07:00 - 21:00', 'assets/images/places/chua-cau.jpg', 1, 1),
(2, 1, 'Nhà cổ Tấn Ký', 'Ngôi nhà cổ hơn 200 năm tuổi lưu giữ nét kiến trúc kết hợp giữa Việt, Hoa và Nhật qua nhiều thế hệ.', '101 Nguyễn Thái Học, Phường Minh An, Hội An', '08:30 - 17:45', 'assets/images/places/nha-co-tan-ky.jpg', 1, 1),
(3, 1, 'Hội quán Phúc Kiến', 'Công trình kiến trúc rực rỡ của cộng đồng người Hoa với không gian thờ Thiên Hậu Thánh Mẫu.', '46 Trần Phú, Phường Minh An, Hội An', '07:00 - 17:00', 'assets/images/places/hoi-quan-phuc-kien.jpg', 1, 1),
(4, 1, 'TEST 1796374348816', 'Da sua', 'Hoi An', '', '', 0, 0),
(5, 1, 'TEST 1796386704088', 'Da sua', 'Hoi An', '', '', 0, 0),
(6, 1, 'a', '123456', '123456', '10:00 - 13:00', '', 0, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `place_images`
--

CREATE TABLE IF NOT EXISTS `place_images` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `place_id` int(11) NOT NULL,
  `image` varchar(255) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `place_id` (`place_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `place_images`
--

INSERT INTO `place_images` (`id`, `place_id`, `image`, `status`) VALUES
(1, 4, 'test.jpg', 0),
(2, 5, 'test.jpg', 0),
(3, 1, 'assets/images/places/chua-cau.jpg', 1),
(4, 2, 'assets/images/places/nha-co-tan-ky.jpg', 1),
(5, 3, 'assets/images/places/hoi-quan-phuc-kien.jpg', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `reviews`
--

CREATE TABLE IF NOT EXISTS `reviews` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `rate` int(100) NOT NULL,
  `content` varchar(100) NOT NULL,
  `date` datetime NOT NULL DEFAULT current_timestamp(),
  `user_id` int(100) NOT NULL,
  `place_id` int(100) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `reviews_ibfk_1` (`place_id`),
  KEY `user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `reviews`
--

INSERT INTO `reviews` (`id`, `rate`, `content`, `date`, `user_id`, `place_id`, `status`) VALUES
(1, 5, 'Rat dep', '2026-12-04 00:00:00', 2, 4, 1),
(2, 5, 'Da sua', '2026-12-04 00:00:00', 2, 5, 1),
(3, 5, 'test', '2026-12-05 00:00:00', 1, 2, 1),
(4, 5, 'hello world', '2026-12-05 00:00:00', 1, 2, 1),
(5, 5, 'ee', '2026-12-05 00:00:00', 2, 2, 0),
(6, 5, 'dd', '2026-12-05 00:00:00', 3, 2, 1),
(7, 5, 'dd', '2026-12-05 00:00:00', 1, 2, 1),
(8, 5, 'dd', '2026-12-05 00:00:00', 1, 2, 1),
(9, 5, '1111', '2026-12-05 00:00:00', 1, 2, 1),
(10, 5, 'dd', '2026-12-05 13:44:59', 1, 2, 1),
(11, 5, '1234', '2026-12-05 13:45:23', 2, 2, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `users`
--

CREATE TABLE IF NOT EXISTS `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone` varchar(20) NOT NULL DEFAULT '',
  `address` varchar(255) NOT NULL DEFAULT '',
  `role` varchar(20) NOT NULL DEFAULT 'user',
  `status` tinyint(1) NOT NULL DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `full_name`, `email`, `phone`, `address`, `role`, `status`, `created_at`) VALUES
(1, 'admin', '123456', 'Nguyễn Chánh Khiêm', 'khiem@hoian.local', '0905111222', 'Đà Nẵng', 'admin', 1, '2026-12-04 05:42:02'),
(2, 'phong', '123456', 'Lê Nhật Phong', 'phong@hoian.local', '0905333444', 'Quảng Nam', 'user', 1, '2026-12-04 05:42:02'),
(3, 'lanh', '123456', 'Trần Kim Lanh', 'lanh@hoian.local', '0905555666', 'Quảng Nam', 'user', 1, '2026-12-04 05:42:02'),
(4, 'khach_khoa', '123456', 'Tài khoản tạm khóa', 'khoa@hoian.local', '0905777888', 'Hội An', 'user', 0, '2026-12-04 05:42:02');

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `contacts`
--
ALTER TABLE `contacts`
  ADD CONSTRAINT `contacts_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE SET NULL;

--
-- Các ràng buộc cho bảng `culture_posts`
--
ALTER TABLE `culture_posts`
  ADD CONSTRAINT `culture_posts_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `categories` (`id`);

--
-- Các ràng buộc cho bảng `favorites`
--
ALTER TABLE `favorites`
  ADD CONSTRAINT `favorites_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `favorites_ibfk_2` FOREIGN KEY (`place_id`) REFERENCES `places` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `places`
--
ALTER TABLE `places`
  ADD CONSTRAINT `places_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `categories` (`id`);

--
-- Các ràng buộc cho bảng `place_images`
--
ALTER TABLE `place_images`
  ADD CONSTRAINT `place_images_ibfk_1` FOREIGN KEY (`place_id`) REFERENCES `places` (`id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `reviews`
--
ALTER TABLE `reviews`
  ADD CONSTRAINT `reviews_ibfk_1` FOREIGN KEY (`place_id`) REFERENCES `places` (`id`),
  ADD CONSTRAINT `reviews_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
