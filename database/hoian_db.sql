CREATE DATABASE IF NOT EXISTS hoian_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hoian_db;
CREATE TABLE IF NOT EXISTS users(
	id INT AUTO_INCREMENT PRIMARY KEY,
	username VARCHAR(50) NOT NULL UNIQUE,
	password VARCHAR(100) NOT NULL,
	full_name VARCHAR(100) NOT NULL,
	email VARCHAR(100) NOT NULL,
	phone VARCHAR(20) NOT NULL DEFAULT '',
	address VARCHAR(255) NOT NULL DEFAULT '',
	role VARCHAR(20) NOT NULL DEFAULT 'user',
	status TINYINT(1) NOT NULL DEFAULT 1,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS categories(
	id INT AUTO_INCREMENT PRIMARY KEY,
	name VARCHAR(100) NOT NULL,
	type VARCHAR(20) NOT NULL,
	description VARCHAR(255) NOT NULL DEFAULT ''
);
CREATE TABLE IF NOT EXISTS places(
	id INT AUTO_INCREMENT PRIMARY KEY,
	cat_id INT NOT NULL,
	title VARCHAR(150) NOT NULL,
	summary VARCHAR(300) NOT NULL,
	address VARCHAR(255) NOT NULL,
	open_hours VARCHAR(100) NOT NULL DEFAULT '',
	image VARCHAR(255) NOT NULL DEFAULT '',
	is_featured TINYINT(1) NOT NULL DEFAULT 0,
	status TINYINT(1) NOT NULL DEFAULT 1,
	FOREIGN KEY(cat_id) REFERENCES categories(id)
);
CREATE TABLE IF NOT EXISTS culture_posts(
	id INT AUTO_INCREMENT PRIMARY KEY,
	cat_id INT NOT NULL,
	title VARCHAR(150) NOT NULL,
	summary VARCHAR(300) NOT NULL,
	address VARCHAR(255) NOT NULL DEFAULT '',
	image VARCHAR(255) NOT NULL DEFAULT '',
	is_featured TINYINT(1) NOT NULL DEFAULT 0,
	status TINYINT(1) NOT NULL DEFAULT 1,
	FOREIGN KEY(cat_id) REFERENCES categories(id)
);
INSERT INTO users(username,password,full_name,email,phone,address,role,status) VALUES
('admin','123456','Nguyễn Chánh Khiêm','khiem@hoian.local','0905111222','Đà Nẵng','admin',1),
('phong','123456','Lê Nhật Phong','phong@hoian.local','0905333444','Quảng Nam','user',1),
('lanh','123456','Trần Kim Lanh','lanh@hoian.local','0905555666','Quảng Nam','user',1),
('khach_khoa','123456','Tài khoản tạm khóa','khoa@hoian.local','0905777888','Hội An','user',0);
INSERT INTO categories(name,type,description) VALUES
('Nhà cổ và Hội quán','place','Các công trình kiến trúc cổ tiêu biểu tại khu phố cổ'),
('Chùa và Đình','place','Công trình tín ngưỡng và biểu tượng giao thoa văn hóa'),
('Làng nghề truyền thống','culture','Làng gốm, làng mộc và làng rau lâu đời quanh Hội An'),
('Văn hóa và Lễ hội','culture','Các sinh hoạt văn hóa dân gian và lễ hội đêm rằm'),
('Ẩm thực phố cổ','culture','Các món ăn đặc trưng gắn với đời sống người dân Hội An');
INSERT INTO places(cat_id,title,summary,address,open_hours,image,is_featured,status) VALUES
(2,'Chùa Cầu Hội An','Công trình cầu mái ngói bắc qua lạch nước nhỏ gắn liền với lịch sử giao thương thế kỷ 17 tại phố cổ.','Đầu đường Nguyễn Thị Minh Khai, Phường Minh An, Hội An','07:00 - 21:00','',1,1),
(1,'Nhà cổ Tấn Ký','Ngôi nhà cổ hơn 200 năm tuổi lưu giữ nét kiến trúc kết hợp giữa Việt, Hoa và Nhật qua nhiều thế hệ.','101 Nguyễn Thái Học, Phường Minh An, Hội An','08:30 - 17:45','',1,1),
(1,'Hội quán Phúc Kiến','Công trình kiến trúc rực rỡ của cộng đồng người Hoa với không gian thờ Thiên Hậu Thánh Mẫu.','46 Trần Phú, Phường Minh An, Hội An','07:00 - 17:00','',1,1);
INSERT INTO culture_posts(cat_id,title,summary,address,image,is_featured,status) VALUES
(4,'Đêm rằm phố cổ Hội An','Không gian thắp sáng bằng hàng nghìn chiếc đèn lồng thủ công dọc theo các tuyến phố đi bộ bên sông Hoài.','Khu phố cổ Hội An, Phường Minh An','',1,1),
(3,'Làng gốm Thanh Hà','Làng nghề thủ công bên sông Thu Bồn nổi tiếng với sản phẩm gốm đất nung mộc mạc làm bằng bàn xoay tay.','Phường Thanh Hà, Thành phố Hội An','',1,1),
(5,'Cao lầu phố cổ','Món sợi truyền thống ăn kèm thịt xá xíu, rau sống Trà Quế và bánh tráng giòn đặc trưng của Hội An.','Các tuyến phố Trần Phú, Phan Châu Trinh, Hội An','',1,1);