<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title><c:out value="${post.title}"/> - Văn hóa Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="sec-head">
				<div>
					<span class="card-tag mb-8"><c:out value="${post.catName}"/></span>
					<h1 class="sec-title"><c:out value="${post.title}"/></h1>
				</div>
				<a class="btn-sub" href="${pageContext.request.contextPath}/culture">Quay lại danh sách</a>
			</div>

			<div class="split">
				<div class="box">
					<c:choose>
						<c:when test="${not empty post.image}">
							<img class="card-img mb-16" src="${pageContext.request.contextPath}/${fn:startsWith(post.image, 'assets/') ? post.image : 'assets/images/culture/'.concat(post.image)}" alt="<c:out value='${post.title}'/>">
						</c:when>
						<c:otherwise>
							<div class="card-img card-ph mb-16"><c:out value="${post.title}"/></div>
						</c:otherwise>
					</c:choose>

					<h3 class="mb-8">Giới thiệu chi tiết</h3>
					<p class="detail-p"><c:out value="${post.summary}"/></p>

					<div class="hero-act mt-16">
						<a class="btn" href="${pageContext.request.contextPath}/culture/itinerary">Xem gợi ý lịch trình</a>
						<a class="btn-sub" href="${pageContext.request.contextPath}/places">Khám phá di tích lân cận</a>
					</div>
				</div>

				<aside class="box">
					<h3 class="mb-14">Thông tin trải nghiệm</h3>
					<div class="info-list">
						<div class="info-row">
							<span class="info-k">Phân loại</span>
							<span><c:out value="${post.catName}"/></span>
						</div>
						<div class="info-row">
							<span class="info-k">Địa điểm / Khu vực</span>
							<span><c:out value="${empty post.address ? 'Khu phố cổ Hội An' : post.address}"/></span>
						</div>
						<div class="info-row">
							<span class="info-k">Đánh dấu</span>
							<span>${post.featured ? 'Trải nghiệm nổi bật tại Hội An' : 'Bài viết chuyên đề văn hóa'}</span>
						</div>
						<div class="info-row">
							<span class="info-k">Góp ý nội dung</span>
							<a class="btn-sub btn-sm mt-12" href="${pageContext.request.contextPath}/culture/contact">Gửi góp ý cho ban quản trị</a>
						</div>
					</div>
				</aside>
			</div>

			<c:if test="${not empty relatedPosts}">
				<div class="sec-head mt-16">
					<h2 class="sec-title">Bài viết cùng chuyên mục</h2>
				</div>
				<div class="grid-3">
					<c:forEach var="r" items="${relatedPosts}">
						<article class="card">
							<c:choose>
								<c:when test="${not empty r.image}">
									<img class="card-img" src="${pageContext.request.contextPath}/${fn:startsWith(r.image, 'assets/') ? r.image : 'assets/images/culture/'.concat(r.image)}" alt="<c:out value='${r.title}'/>">
								</c:when>
								<c:otherwise>
									<div class="card-img card-ph"><c:out value="${r.title}"/></div>
								</c:otherwise>
							</c:choose>
							<div class="card-body">
								<span class="card-tag"><c:out value="${r.catName}"/></span>
								<h3 class="card-title"><c:out value="${r.title}"/></h3>
								<p class="card-desc"><c:out value="${r.summary}"/></p>
								<div class="card-foot">
									<a class="btn btn-sm" href="${pageContext.request.contextPath}/culture/detail?id=${r.id}">Xem chi tiết</a>
								</div>
							</div>
						</article>
					</c:forEach>
				</div>
			</c:if>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
