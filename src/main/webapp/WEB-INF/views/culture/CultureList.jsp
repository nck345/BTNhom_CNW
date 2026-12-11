<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Văn hóa, Làng nghề &amp; Ẩm thực Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="sec-head">
				<div>
					<h1 class="sec-title">Văn hóa, Làng nghề &amp; Ẩm thực</h1>
					<p class="cmt-meta">Khám phá các giá trị văn hóa dân gian, làng nghề truyền thống và đặc sản phố cổ Hội An.</p>
				</div>
				<div class="act-row">
					<a class="btn" href="${pageContext.request.contextPath}/culture/itinerary">Gợi ý lịch trình tham quan</a>
					<c:if test="${isLoggedIn}">
						<a class="btn-sub" href="${pageContext.request.contextPath}/culture/favorites">Địa điểm yêu thích</a>
					</c:if>
				</div>
			</div>

			<form class="bar" action="${pageContext.request.contextPath}/culture" method="get">
				<input class="inp" type="text" name="keyword" value="<c:out value='${keyword}'/>" placeholder="Tìm bài viết văn hóa, làng nghề, món ăn hoặc địa điểm...">
				<select class="sel" name="catId">
					<option value="0">Tất cả danh mục văn hóa</option>
					<c:forEach var="c" items="${categories}">
						<option value="${c.id}" ${catId == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
					</c:forEach>
				</select>
				<button class="btn" type="submit">Lọc &amp; Tìm kiếm</button>
				<c:if test="${not empty keyword || catId > 0}">
					<a class="btn-sub" href="${pageContext.request.contextPath}/culture">Xóa lọc</a>
				</c:if>
			</form>

			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>

			<c:choose>
				<c:when test="${empty posts}">
					<div class="box txt-center">
						<p>Chưa tìm thấy bài viết văn hóa nào phù hợp với từ khóa hoặc danh mục đã chọn.</p>
					</div>
				</c:when>
				<c:otherwise>
					<div class="grid-3">
						<c:forEach var="p" items="${posts}">
							<article class="card">
								<c:choose>
									<c:when test="${not empty p.image}">
										<img class="card-img" src="${pageContext.request.contextPath}/${fn:startsWith(p.image, 'assets/') ? p.image : 'assets/images/culture/'.concat(p.image)}" alt="<c:out value='${p.title}'/>">
									</c:when>
									<c:otherwise>
										<div class="card-img card-ph"><c:out value="${p.title}"/></div>
									</c:otherwise>
								</c:choose>
								<div class="card-body">
									<div class="act-row">
										<span class="card-tag"><c:out value="${p.catName}"/></span>
										<c:if test="${p.featured}">
											<span class="badge badge-warn">Nổi bật</span>
										</c:if>
									</div>
									<h3 class="card-title"><c:out value="${p.title}"/></h3>
									<p class="card-desc"><c:out value="${p.summary}"/></p>
									<c:if test="${not empty p.address}">
										<p class="cmt-meta"><c:out value="${p.address}"/></p>
									</c:if>
									<div class="card-foot">
										<a class="btn btn-sm" href="${pageContext.request.contextPath}/culture/detail?id=${p.id}">Xem chi tiết</a>
										<span class="cmt-meta">Văn hóa</span>
									</div>
								</div>
							</article>
						</c:forEach>
					</div>
				</c:otherwise>
			</c:choose>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
