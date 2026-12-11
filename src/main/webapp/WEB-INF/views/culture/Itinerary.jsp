<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Gợi ý lịch trình tham quan Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="hero">
		<div class="wrap">
			<h1 class="hero-title">Gợi ý lịch trình tham quan Hội An</h1>
			<p class="hero-sub">Kết hợp tham quan di tích kiến trúc cổ, trải nghiệm làng nghề truyền thống và thưởng thức ẩm thực đặc sản phố Hội.</p>
			<div class="hero-act">
				<a class="${duration == 'half' ? 'btn' : 'btn-sub'}" href="${pageContext.request.contextPath}/culture/itinerary?days=half">Lịch trình nửa ngày</a>
				<a class="${duration == '1day' ? 'btn' : 'btn-sub'}" href="${pageContext.request.contextPath}/culture/itinerary?days=1day">Lịch trình 1 ngày</a>
				<a class="${duration == '2days' ? 'btn' : 'btn-sub'}" href="${pageContext.request.contextPath}/culture/itinerary?days=2days">Lịch trình 2 ngày</a>
			</div>
		</div>
	</section>

	<section class="sec">
		<div class="wrap">
			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>

			<div class="split">
				<div class="box">
					<c:choose>
						<c:when test="${duration == 'half'}">
							<h2 class="mb-14">Lịch trình khám phá nhanh nửa ngày</h2>
							<div class="info-list">
								<div class="info-row">
									<span class="info-k">14:00 - 16:00 | Dạo bước khu phố cổ</span>
									<p>Khởi hành từ Chùa Cầu Hội An, ghé thăm Nhà cổ Tấn Ký và Hội quán Phúc Kiến trên tuyến đường Trần Phú - Nguyễn Thái Học.</p>
								</div>
								<div class="info-row">
									<span class="info-k">16:30 - 18:00 | Thưởng thức ẩm thực phố cổ</span>
									<p>Dùng bữa với Cao lầu, bánh mì và nước Mót tại khu vực trung tâm phố cổ.</p>
								</div>
								<div class="info-row">
									<span class="info-k">18:30 - 21:00 | Phố đèn lồng sông Hoài</span>
									<p>Ngắm đèn lồng thắp sáng bên sông Hoài, trải nghiệm hát bài chòi dân gian và đi bộ chợ đêm.</p>
								</div>
							</div>
						</c:when>
						<c:when test="${duration == '2days'}">
							<h2 class="mb-14">Lịch trình trải nghiệm trọn vẹn 2 ngày 1 đêm</h2>
							<div class="info-list">
								<div class="info-row">
									<span class="info-k">Ngày 1 - Sáng | Kiến trúc di sản phố cổ</span>
									<p>Tham quan Chùa Cầu, Nhà cổ Tấn Ký, Hội quán Phúc Kiến vào khung giờ sáng yên tĩnh để chụp ảnh và tìm hiểu lịch sử thương cảng.</p>
								</div>
								<div class="info-row">
									<span class="info-k">Ngày 1 - Chiều &amp; Tối | Ẩm thực &amp; Đêm rằm sông Hoài</span>
									<p>Thưởng thức Cao lầu, Mỳ Quảng; buổi tối dạo thuyền hoa đăng sông Hoài và xem hát bài chòi.</p>
								</div>
								<div class="info-row">
									<span class="info-k">Ngày 2 - Sáng | Làng nghề truyền thống</span>
									<p>Di chuyển đến Làng gốm Thanh Hà nặn gốm bằng bàn xoay tay và trải nghiệm trồng rau hữu cơ tại Làng rau Trà Quế.</p>
								</div>
								<div class="info-row">
									<span class="info-k">Ngày 2 - Chiều | Mua sắm &amp; Quà lưu niệm</span>
									<p>Thưởng thức đặc sản địa phương, chọn mua đèn lồng thủ công và sản phẩm gốm trước khi kết thúc hành trình.</p>
								</div>
							</div>
						</c:when>
						<c:otherwise>
							<h2 class="mb-14">Lịch trình tiêu chuẩn 1 ngày tại Hội An</h2>
							<div class="info-list">
								<div class="info-row">
									<span class="info-k">08:00 - 11:30 | Cụm di tích trung tâm</span>
									<p>Tham quan Chùa Cầu Hội An, Nhà cổ Tấn Ký và Hội quán Phúc Kiến trong khung giờ mở cửa buổi sáng.</p>
								</div>
								<div class="info-row">
									<span class="info-k">11:30 - 13:30 | Ẩm thực đặc sản</span>
									<p>Thưởng thức Cao lầu phố cổ và Mỳ Quảng tại các quán truyền thống dọc đường Trần Phú, Phan Châu Trinh.</p>
								</div>
								<div class="info-row">
									<span class="info-k">14:00 - 17:00 | Trải nghiệm làng nghề</span>
									<p>Ghé thăm Làng gốm Thanh Hà bên sông Thu Bồn hoặc Làng rau Trà Quế để cảm nhận đời sống bản địa.</p>
								</div>
								<div class="info-row">
									<span class="info-k">18:00 - 21:00 | Không gian văn hóa đêm</span>
									<p>Dạo phố đi bộ đèn lồng, thưởng thức Hát bài chòi và ngắm cảnh sông Hoài về đêm.</p>
								</div>
							</div>
						</c:otherwise>
					</c:choose>
				</div>

				<aside class="box">
					<h3 class="mb-14">Điểm gợi ý nổi bật từ CSDL</h3>
					<div class="info-list">
						<c:forEach var="p" items="${places}" end="2">
							<div class="info-row">
								<span class="info-k">Di tích</span>
								<div><a href="${pageContext.request.contextPath}/places/detail?id=${p.id}"><strong><c:out value="${p.title}"/></strong></a></div>
								<div class="cmt-meta"><c:out value="${p.address}"/></div>
							</div>
						</c:forEach>
						<c:forEach var="c" items="${cultures}" end="2">
							<div class="info-row">
								<span class="info-k"><c:out value="${c.catName}"/></span>
								<div><a href="${pageContext.request.contextPath}/culture/detail?id=${c.id}"><strong><c:out value="${c.title}"/></strong></a></div>
								<div class="cmt-meta"><c:out value="${c.address}"/></div>
							</div>
						</c:forEach>
					</div>
					<div class="mt-16">
						<c:choose>
							<c:when test="${not empty sessionScope.usr}">
								<a class="btn btn-sm" href="${pageContext.request.contextPath}/culture/favorites">Mở danh sách yêu thích của tôi</a>
							</c:when>
							<c:otherwise>
								<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/login">Đăng nhập để lưu điểm yêu thích</a>
							</c:otherwise>
						</c:choose>
					</div>
				</aside>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
