# Website Giới Thiệu Khu Di Tích Hội An

Dự án bài tập nhóm môn Công Nghệ Web cho 3 thành viên làm việc ngang hàng bằng Java JSP-Servlet theo mô hình MVC và cơ sở dữ liệu MySQL.

## Cấu trúc thư mục và phạm vi làm việc

```text
BTNhom_CNW/
├── README.md                           : Tài liệu mô tả cấu trúc dự án và bảng phân công nhiệm vụ theo phân hệ
├── pom.xml                             : Tệp cấu hình thư viện và đóng gói nếu nhóm chạy dự án Maven
├── database/                           : Chứa tệp SQL khởi tạo 7 bảng dữ liệu và tài khoản mẫu
└── src/                                : Mã nguồn chính của ứng dụng Java Web
    └── main/                           : Thư mục chuẩn chứa mã Java và tài nguyên web
        ├── java/                       : Mã nguồn Java phía máy chủ theo mô hình MVC
        │   ├── controller/             : Các Servlet tiếp nhận request, kiểm tra Session phân quyền và điều hướng
        │   │   ├── shared/             : Bộ lọc hoặc lớp kiểm tra Session phân quyền dùng chung
        │   │   ├── account/            : Servlet của Nguyễn Chánh Khiêm cho trang chủ, đăng nhập, tài khoản và danh mục
        │   │   ├── places/             : Servlet của Lê Nhật Phong cho lịch sử, di tích và bình luận
        │   │   └── culture/            : Servlet của Trần Kim Lanh cho văn hóa, ẩm thực, yêu thích và góp ý
        │   └── model/                  : Tầng xử lý dữ liệu và nghiệp vụ của cả 3 thành viên
        │       ├── bean/               : Các lớp JavaBean ánh xạ thuộc tính của từng bảng dữ liệu
        │       │   ├── account/        : Bean bảng users và categories của Nguyễn Chánh Khiêm
        │       │   ├── places/         : Bean bảng places và comments của Lê Nhật Phong
        │       │   └── culture/        : Bean bảng culture_posts, favorites và contacts của Trần Kim Lanh
        │       ├── bo/                 : Các lớp nghiệp vụ làm cầu nối giữa Servlet và DAO
        │       │   ├── account/        : Lớp nghiệp vụ tài khoản và danh mục của Nguyễn Chánh Khiêm
        │       │   ├── places/         : Lớp nghiệp vụ di tích và bình luận của Lê Nhật Phong
        │       │   └── culture/        : Lớp nghiệp vụ văn hóa, yêu thích và góp ý của Trần Kim Lanh
        │       └── dao/                : Lớp kết nối MySQL và các lớp truy vấn SQL
        │           ├── shared/         : Lớp kết nối MySQL JDBC dùng chung cho toàn dự án
        │           ├── account/        : Lớp truy vấn SQL bảng users và categories của Nguyễn Chánh Khiêm
        │           ├── places/         : Lớp truy vấn SQL bảng places và comments của Lê Nhật Phong
        │           └── culture/        : Lớp truy vấn SQL bảng culture_posts, favorites và contacts của Trần Kim Lanh
        └── webapp/                     : Thư mục web gốc chứa tài nguyên công khai và giao diện JSP
            ├── index.jsp               : Điểm vào trang chủ đầu tiên do Nguyễn Chánh Khiêm phụ trách
            ├── assets/                 : Tài nguyên tĩnh đặt ngoài WEB-INF để trình duyệt tải trực tiếp
            │   ├── common.css          : Tệp CSS gốc phong cách Phố cổ cổ điển để đồng bộ giao diện
            │   ├── template.html       : Tệp HTML mẫu chứa các khối chuẩn để cả nhóm tham khảo
            │   └── images/             : Kho hình ảnh tách riêng theo từng phân hệ để tránh trùng tên
            │       ├── common/         : Ảnh logo, banner trang chủ và ảnh dùng chung do Nguyễn Chánh Khiêm quản lý
            │       ├── places/         : Ảnh các khu di tích và tư liệu lịch sử do Lê Nhật Phong quản lý
            │       └── culture/        : Ảnh văn hóa, làng nghề, ẩm thực và lịch trình do Trần Kim Lanh quản lý
            └── WEB-INF/                : Thư mục được Tomcat bảo vệ, chặn truy cập trực tiếp từ trình duyệt
                ├── web.xml             : Tệp cấu hình Servlet và định tuyến của ứng dụng Java Web
                ├── lib/                : Chứa các tệp thư viện jar như JDBC MySQL và JSTL
                └── views/              : Toàn bộ trang giao diện JSP chỉ được mở thông qua Servlet
                    ├── shared/         : Các đoạn JSP dùng chung gồm Header, Footer và menu quản trị
                    ├── account/        : Giao diện JSP của Nguyễn Chánh Khiêm cho tài khoản, đăng nhập, hồ sơ và danh mục
                    ├── places/         : Giao diện JSP của Lê Nhật Phong cho lịch sử, di tích và bình luận
                    └── culture/        : Giao diện JSP của Trần Kim Lanh cho văn hóa, ẩm thực, yêu thích và góp ý
```

Các tệp Java đặt trong thư mục con của từng người cần khai báo đúng dòng `package` khớp với đường dẫn thư mục, chẳng hạn `package controller.places;` hoặc `package model.dao.culture;`, đồng thời đặt `public` cho các lớp cần gọi chéo giữa ba phân hệ.

## Bảng phân công nhiệm vụ chính theo phân hệ

| Thành viên | Trang giao diện người dùng | Logic và phân quyền phụ trách | Trang Quản trị viên |
| :--- | :--- | :--- | :--- |
| Nguyễn Chánh Khiêm | Trang Chủ với mục điểm đến nổi bật và tìm kiếm tổng hợp; trang Đăng nhập, Đăng ký, Hồ sơ cá nhân, Đổi mật khẩu và trang báo lỗi không đủ quyền. | Viết đủ Servlet, Bean, BO, DAO cho tài khoản và danh mục; lưu và so sánh trực tiếp mật khẩu văn bản thuần với bảng `users`, không mã hóa; quản lý Session đăng nhập, đăng xuất và viết hàm kiểm tra 3 vai trò gồm `guest`, `user`, `admin` để cả nhóm dùng chung. | Quản lý danh sách tài khoản, khóa hoặc mở khóa tài khoản, cấp hoặc hạ quyền quản trị và quản lý danh mục phân loại chung. |
| Lê Nhật Phong | Trang Lịch sử phố cổ; trang Danh sách di tích có lọc theo nhóm và tìm kiếm; trang Chi tiết di tích ghi địa chỉ dạng văn bản, giờ mở cửa, thư viện ảnh và khung Bình luận. | Viết đủ Servlet, Bean, BO, DAO cho di tích và bình luận; truy vấn danh sách, lọc và tìm kiếm di tích; chặn `guest` viết đánh giá; chỉ cho phép `user` đã đăng nhập gửi bình luận, đánh giá sao và tự sửa, xóa bình luận của chính mình. | Thêm, sửa, xóa thông tin di tích, địa chỉ văn bản và hình ảnh; kiểm duyệt hoặc xóa các bình luận vi phạm. |
| Trần Kim Lanh | Trang Văn hóa, Làng nghề và Ẩm thực; trang Gợi ý lịch trình tham quan; trang Danh sách địa điểm đã lưu của thành viên và trang Liên hệ góp ý. | Viết đủ Servlet, Bean, BO, DAO cho bài văn hóa, yêu thích và góp ý; truy vấn, lọc bài viết văn hóa ẩm thực; chặn `guest` lưu điểm yêu thích; chỉ cho phép `user` lưu, bỏ lưu địa điểm theo tài khoản và xem lại trạng thái các góp ý đã gửi. | Thêm, sửa, xóa bài viết văn hóa, làng nghề, ẩm thực; xem danh sách góp ý liên hệ để đánh dấu đã xử lý hoặc xóa. |
