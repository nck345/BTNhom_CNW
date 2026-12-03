<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Trang chủ - Khu Di Tích Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="hero">
		<div class="wrap">
			<h1 class="hero-title">Khám phá Khu Di Tích Phố Cổ Hội An</h1>
			<p class="hero-sub">Tra cứu thông tin kiến trúc di tích, lịch sử thương cảng, làng nghề truyền thống và nét ẩm thực đặc trưng xứ Quảng.</p>
			<div class="hero-act">
				<a class="btn" href="${pageContext.request.contextPath}/places">Xem các di tích</a>
				<a class="btn-sub" href="${pageContext.request.contextPath}/culture">Khám phá văn hóa</a>
			</div>
		</div>
	</section>
	<section class="sec">
		<div class="wrap">
			<form class="bar" action="${pageContext.request.contextPath}/home" method="get">
				<input class="inp" type="text" name="kw" value="<c:out value='${kw}'/>" placeholder="Tìm di tích, làng nghề, món ăn hoặc địa chỉ">
				<select class="sel" name="cat">
					<option value="0">Tất cả danh mục</option>
					<c:forEach var="c" items="${cat_lst}">
						<option value="${c.id}" ${cat_id==c.id?'selected':''}><c:out value="${c.name}"/></option>
					</c:forEach>
				</select>
				<button class="btn" type="submit">Tìm kiếm</button>
				<c:if test="${is_srch}">
					<a class="btn-sub" href="${pageContext.request.contextPath}/home">Xóa lọc</a>
				</c:if>
			</form>
			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>
			<div class="sec-head">
				<h2 class="sec-title">
					<c:choose>
						<c:when test="${is_srch}">Kết quả tìm kiếm</c:when>
						<c:otherwise>Điểm đến và nét văn hóa nổi bật</c:otherwise>
					</c:choose>
				</h2>
			</div>
			<c:choose>
				<c:when test="${empty item_lst}">
					<div class="box txt-center">
						<p>Chưa tìm thấy nội dung phù hợp với từ khóa hoặc danh mục đã chọn.</p>
					</div>
				</c:when>
				<c:otherwise>
					<div class="grid-3">
						<c:forEach var="it" items="${item_lst}">
							<article class="card">
								<c:choose>
									<c:when test="${not empty it.img}">
										<img class="card-img" src="${pageContext.request.contextPath}/${it.img}" alt="<c:out value='${it.title}'/>">
									</c:when>
									<c:otherwise>
										<div class="card-img card-ph"><c:out value="${it.title}"/></div>
									</c:otherwise>
								</c:choose>
								<div class="card-body">
									<span class="card-tag"><c:out value="${it.cat}"/></span>
									<h3 class="card-title"><c:out value="${it.title}"/></h3>
									<p class="card-desc"><c:out value="${it.sum}"/></p>
									<div class="card-foot">
										<c:choose>
											<c:when test="${it.kind=='place'}">
												<a class="btn btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${it.id}">Xem chi tiết</a>
											</c:when>
											<c:otherwise>
												<a class="btn btn-sm" href="${pageContext.request.contextPath}/culture/detail?id=${it.id}">Xem chi tiết</a>
											</c:otherwise>
										</c:choose>
										<span class="cmt-meta"><c:out value="${it.kind=='place'?'Di tích':'Văn hóa'}"/></span>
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