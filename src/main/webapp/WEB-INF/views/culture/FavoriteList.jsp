<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Địa điểm yêu thích - Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="sec-head">
				<div>
					<h1 class="sec-title">Danh sách địa điểm đã lưu</h1>
					<p class="cmt-meta">Quản lý các điểm di tích yêu thích của tài khoản <strong><c:out value="${sessionScope.usr.fname}"/></strong>.</p>
				</div>
				<a class="btn-sub" href="${pageContext.request.contextPath}/places">Khám phá thêm di tích</a>
			</div>

			<c:if test="${not empty ok}">
				<div class="alert alert-ok"><c:out value="${ok}"/></div>
			</c:if>
			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>

			<c:choose>
				<c:when test="${empty favorites}">
					<div class="box txt-center mb-16">
						<p class="mb-14">Bạn chưa lưu địa điểm nào vào danh sách yêu thích.</p>
						<a class="btn btn-sm" href="${pageContext.request.contextPath}/places">Xem danh sách di tích</a>
					</div>
				</c:when>
				<c:otherwise>
					<div class="grid-3 mb-16">
						<c:forEach var="f" items="${favorites}">
							<article class="card">
								<c:choose>
									<c:when test="${not empty f.placeImage}">
										<img class="card-img" src="${pageContext.request.contextPath}/${fn:startsWith(f.placeImage, 'assets/') ? f.placeImage : 'assets/images/'.concat(f.placeImage)}" alt="<c:out value='${f.placeTitle}'/>">
									</c:when>
									<c:otherwise>
										<div class="card-img card-ph"><c:out value="${f.placeTitle}"/></div>
									</c:otherwise>
								</c:choose>
								<div class="card-body">
									<span class="card-tag"><c:out value="${f.catName}"/></span>
									<h3 class="card-title"><c:out value="${f.placeTitle}"/></h3>
									<p class="card-desc"><c:out value="${f.placeSummary}"/></p>
									<p class="cmt-meta"><c:out value="${f.placeAddress}"/></p>
									<c:if test="${not empty f.createdAt}">
										<p class="cmt-meta">Đã lưu: <fmt:formatDate value="${f.createdAt}" pattern="dd/MM/yyyy HH:mm"/></p>
									</c:if>
									<div class="card-foot">
										<a class="btn btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${f.placeId}">Xem chi tiết</a>
										<form class="in-form" action="${pageContext.request.contextPath}/culture/favorites" method="post" onsubmit="return confirm('Bỏ lưu địa điểm này khỏi danh sách yêu thích?');">
											<input type="hidden" name="action" value="remove">
											<input type="hidden" name="placeId" value="${f.placeId}">
											<button class="btn-acc btn-sm" type="submit">Bỏ lưu</button>
										</form>
									</div>
								</div>
							</article>
						</c:forEach>
					</div>
				</c:otherwise>
			</c:choose>

			<c:if test="${not empty unsavedPlaces}">
				<div class="sec-head mt-16">
					<h2 class="sec-title">Gợi ý lưu thêm địa điểm</h2>
				</div>
				<div class="grid-3">
					<c:forEach var="p" items="${unsavedPlaces}">
						<article class="card">
							<c:choose>
								<c:when test="${not empty p.image}">
									<img class="card-img" src="${pageContext.request.contextPath}/${fn:startsWith(p.image, 'assets/') ? p.image : 'assets/images/'.concat(p.image)}" alt="<c:out value='${p.title}'/>">
								</c:when>
								<c:otherwise>
									<div class="card-img card-ph"><c:out value="${p.title}"/></div>
								</c:otherwise>
							</c:choose>
							<div class="card-body">
								<h3 class="card-title"><c:out value="${p.title}"/></h3>
								<p class="card-desc"><c:out value="${p.summary}"/></p>
								<p class="cmt-meta"><c:out value="${p.address}"/></p>
								<div class="card-foot">
									<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${p.id}">Chi tiết</a>
									<form class="in-form" action="${pageContext.request.contextPath}/culture/favorites" method="post">
										<input type="hidden" name="action" value="add">
										<input type="hidden" name="placeId" value="${p.id}">
										<button class="btn btn-sm" type="submit">Lưu yêu thích</button>
									</form>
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
