-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th12 04, 2026 lúc 01:36 PM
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

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `categories`
--

CREATE TABLE `categories` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `type` varchar(20) NOT NULL,
  `description` varchar(255) NOT NULL DEFAULT ''
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `categories`
--

INSERT INTO `categories` (`id`, `name`, `type`, `description`) VALUES
(1, 'Nhà cổ và Hội quán', 'place', 'Các công trình kiến trúc cổ tiêu biểu tại khu phố cổ'),
(2, 'Chùa và Đình', 'place', 'Công trình tín ngưỡng và biểu tượng giao thoa văn hóa'),
(3, 'Làng nghề truyền thống', 'culture', 'Làng gốm, làng mộc và làng rau lâu đời quanh Hội An'),
(4, 'Văn hóa và Lễ hội', 'culture', 'Các sinh hoạt văn hóa dân gian và lễ hội đêm rằm'),
(5, 'Ẩm thực phố cổ', 'culture', 'Các món ăn đặc trưng gắn với đời sống người dân Hội An');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `culture_posts`
--

CREATE TABLE `culture_posts` (
  `id` int(11) NOT NULL,
  `cat_id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `summary` varchar(300) NOT NULL,
  `address` varchar(255) NOT NULL DEFAULT '',
  `image` varchar(255) NOT NULL DEFAULT '',
  `is_featured` tinyint(1) NOT NULL DEFAULT 0,
  `status` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `culture_posts`
--

INSERT INTO `culture_posts` (`id`, `cat_id`, `title`, `summary`, `address`, `image`, `is_featured`, `status`) VALUES
(1, 4, 'Đêm rằm phố cổ Hội An', 'Không gian thắp sáng bằng hàng nghìn chiếc đèn lồng thủ công dọc theo các tuyến phố đi bộ bên sông Hoài.', 'Khu phố cổ Hội An, Phường Minh An', '', 1, 1),
(2, 3, 'Làng gốm Thanh Hà', 'Làng nghề thủ công bên sông Thu Bồn nổi tiếng với sản phẩm gốm đất nung mộc mạc làm bằng bàn xoay tay.', 'Phường Thanh Hà, Thành phố Hội An', '', 1, 1),
(3, 5, 'Cao lầu phố cổ', 'Món sợi truyền thống ăn kèm thịt xá xíu, rau sống Trà Quế và bánh tráng giòn đặc trưng của Hội An.', 'Các tuyến phố Trần Phú, Phan Châu Trinh, Hội An', '', 1, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `places`
--

CREATE TABLE `places` (
  `id` int(11) NOT NULL,
  `cat_id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `summary` varchar(300) NOT NULL,
  `address` varchar(255) NOT NULL,
  `open_hours` varchar(100) NOT NULL DEFAULT '',
  `image` varchar(255) NOT NULL DEFAULT '',
  `is_featured` tinyint(1) NOT NULL DEFAULT 0,
  `status` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `places`
--

INSERT INTO `places` (`id`, `cat_id`, `title`, `summary`, `address`, `open_hours`, `image`, `is_featured`, `status`) VALUES
(1, 2, 'Chùa Cầu Hội An', 'Công trình cầu mái ngói bắc qua lạch nước nhỏ gắn liền với lịch sử giao thương thế kỷ 17 tại phố cổ.', 'Đầu đường Nguyễn Thị Minh Khai, Phường Minh An, Hội An', '07:00 - 21:00', '', 1, 1),
(2, 1, 'Nhà cổ Tấn Ký', 'Ngôi nhà cổ hơn 200 năm tuổi lưu giữ nét kiến trúc kết hợp giữa Việt, Hoa và Nhật qua nhiều thế hệ.', '101 Nguyễn Thái Học, Phường Minh An, Hội An', '08:30 - 17:45', '', 1, 1),
(3, 1, 'Hội quán Phúc Kiến', 'Công trình kiến trúc rực rỡ của cộng đồng người Hoa với không gian thờ Thiên Hậu Thánh Mẫu.', '46 Trần Phú, Phường Minh An, Hội An', '07:00 - 17:00', '', 1, 1),
(4, 1, 'TEST 1796374348816', 'Da sua', 'Hoi An', '', '', 0, 0),
(5, 1, 'TEST 1796386704088', 'Da sua', 'Hoi An', '', '', 0, 0);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `place_images`
--

CREATE TABLE `place_images` (
  `id` int(11) NOT NULL,
  `place_id` int(11) NOT NULL,
  `image` varchar(255) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `place_images`
--

INSERT INTO `place_images` (`id`, `place_id`, `image`, `status`) VALUES
(1, 4, 'test.jpg', 0),
(2, 5, 'test.jpg', 0);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `reviews`
--

CREATE TABLE `reviews` (
  `id` int(11) NOT NULL,
  `rate` int(100) NOT NULL,
  `content` varchar(100) NOT NULL,
  `date` date NOT NULL,
  `user_id` int(100) NOT NULL,
  `place_id` int(100) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `reviews`
--

INSERT INTO `reviews` (`id`, `rate`, `content`, `date`, `user_id`, `place_id`, `status`) VALUES
(1, 5, 'Rat dep', '2026-12-04', 2, 4, 1),
(2, 5, 'Da sua', '2026-12-04', 2, 5, 0);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone` varchar(20) NOT NULL DEFAULT '',
  `address` varchar(255) NOT NULL DEFAULT '',
  `role` varchar(20) NOT NULL DEFAULT 'user',
  `status` tinyint(1) NOT NULL DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `full_name`, `email`, `phone`, `address`, `role`, `status`, `created_at`) VALUES
(1, 'admin', '123456', 'Nguyễn Chánh Khiêm', 'khiem@hoian.local', '0905111222', 'Đà Nẵng', 'admin', 1, '2026-12-04 05:42:02'),
(2, 'phong', '123456', 'Lê Nhật Phong', 'phong@hoian.local', '0905333444', 'Quảng Nam', 'user', 1, '2026-12-04 05:42:02'),
(3, 'lanh', '123456', 'Trần Kim Lanh', 'lanh@hoian.local', '0905555666', 'Quảng Nam', 'user', 1, '2026-12-04 05:42:02'),
(4, 'khach_khoa', '123456', 'Tài khoản tạm khóa', 'khoa@hoian.local', '0905777888', 'Hội An', 'user', 0, '2026-12-04 05:42:02');

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`);

--
-- Chỉ mục cho bảng `culture_posts`
--
ALTER TABLE `culture_posts`
  ADD PRIMARY KEY (`id`),
  ADD KEY `cat_id` (`cat_id`);

--
-- Chỉ mục cho bảng `places`
--
ALTER TABLE `places`
  ADD PRIMARY KEY (`id`),
  ADD KEY `cat_id` (`cat_id`);

--
-- Chỉ mục cho bảng `place_images`
--
ALTER TABLE `place_images`
  ADD PRIMARY KEY (`id`),
  ADD KEY `place_id` (`place_id`);

--
-- Chỉ mục cho bảng `reviews`
--
ALTER TABLE `reviews`
  ADD PRIMARY KEY (`id`),
  ADD KEY `reviews_ibfk_1` (`place_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Chỉ mục cho bảng `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `categories`
--
ALTER TABLE `categories`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `culture_posts`
--
ALTER TABLE `culture_posts`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT cho bảng `places`
--
ALTER TABLE `places`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `place_images`
--
ALTER TABLE `place_images`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `reviews`
--
ALTER TABLE `reviews`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `culture_posts`
--
ALTER TABLE `culture_posts`
  ADD CONSTRAINT `culture_posts_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `categories` (`id`);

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
