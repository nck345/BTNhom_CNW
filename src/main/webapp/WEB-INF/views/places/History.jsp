<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lịch sử phố cổ Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="hero">
		<div class="wrap">
			<h1 class="hero-title">Lịch sử phố cổ Hội An</h1>
			<p class="hero-sub">Từ một thương cảng sầm uất của vùng Đông Nam Á đến di sản văn hóa thế giới.</p>
			<div class="hero-act">
				<a class="btn" href="${pageContext.request.contextPath}/places">Khám phá di tích</a>
			</div>
		</div>
	</section>

	<section class="sec">
		<div class="wrap">
			<div class="split">
				<div>
					<div class="box mb-16">
						<h2 class="mb-8">Thương cảng Hội An</h2>
						<p class="detail-p">Nằm bên bờ sông Thu Bồn, Hội An từng là điểm dừng chân quan trọng trên con đường buôn bán đường biển. Từ khoảng thế kỷ 16 đến thế kỷ 17, thương nhân Nhật Bản, Trung Hoa và nhiều nước phương Tây đến đây trao đổi tơ lụa, gốm sứ, hương liệu và các sản phẩm vùng Quảng Nam.</p>
					</div>
					<div class="box mb-16">
						<h2 class="mb-8">Sự giao thoa văn hóa</h2>
						<p class="detail-p">Các cộng đồng thương nhân định cư lâu dài đã để lại dấu ấn trong kiến trúc, tín ngưỡng và ẩm thực. Chùa Cầu, các hội quán của người Hoa và những ngôi nhà cổ kết hợp phong cách Việt, Hoa, Nhật là minh chứng cho quá trình đó.</p>
					</div>
					<div class="box mb-16">
						<h2 class="mb-8">Thời kỳ suy giảm</h2>
						<p class="detail-p">Từ cuối thế kỷ 18 và nhất là thế kỷ 19, cửa sông bị bồi lấp khiến tàu lớn khó cập bến, trong khi Đà Nẵng dần trở thành cảng chính của khu vực. Hoạt động thương mại giảm sút, nhờ vậy khu phố cổ ít bị xây dựng lại và giữ được nhiều công trình xưa.</p>
					</div>
					<div class="box">
						<h2 class="mb-8">Di sản thế giới</h2>
						<p class="detail-p">Năm 1999, khu phố cổ Hội An được UNESCO công nhận là Di sản văn hóa thế giới nhờ sự bảo tồn tốt của một thương cảng truyền thống Đông Nam Á.</p>
					</div>
				</div>

				<div class="box info-list">
					<div class="info-row"><span class="info-k">Thế kỷ 16 - 17</span>Thương cảng phát triển mạnh</div>
					<div class="info-row"><span class="info-k">Thế kỷ 18 - 19</span>Cửa sông bồi lấp, thương mại suy giảm</div>
					<div class="info-row"><span class="info-k">1999</span>UNESCO công nhận Di sản văn hóa thế giới</div>
				</div>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
