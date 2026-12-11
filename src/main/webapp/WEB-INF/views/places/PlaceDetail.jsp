<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chi tiết di tích</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
<section class="sec">
<div class="wrap">
	<h1 class="sec-title mb-16"><c:out value="${place.title}"/></h1>
	<c:if test="${not empty ok}"><div class="alert alert-ok"><c:out value="${ok}"/></div></c:if>
	<c:if test="${not empty err}"><div class="alert alert-err"><c:out value="${err}"/></div></c:if>

	<div class="split">
		<div>
			<p class="detail-p"><c:out value="${place.summary}"/></p>

			<div class="grid-3 mb-16">
				<c:forEach var="i" items="${images}">
					<div class="card">
						<img class="card-img" alt="<c:out value='${place.title}'/>"
							src="${pageContext.request.contextPath}/${fn:startsWith(i.image, 'assets/') ? i.image : 'assets/images/'.concat(i.image)}">
					</div>
				</c:forEach>
			</div>

			<div class="box">
				<h3 class="mb-14">Bình luận</h3>

				<c:if test="${not empty sessionScope.usr}">
					<form action="${pageContext.request.contextPath}/review" method="post" class="mb-16">
						<input type="hidden" name="action" value="add">
						<input type="hidden" name="placeId" value="${place.id}">
						<div class="fld">
							<label class="lbl" for="rate">Số sao</label>
							<select class="sel" id="rate" name="rate">
								<c:forEach var="s" begin="1" end="5">
									<option value="${6 - s}">${6 - s} sao</option>
								</c:forEach>
							</select>
						</div>
						<div class="fld">
							<label class="lbl" for="content">Nội dung</label>
							<textarea class="txtarea" id="content" name="content" required></textarea>
						</div>
						<button class="btn" type="submit">Gửi bình luận</button>
					</form>
				</c:if>
				<c:if test="${empty sessionScope.usr}">
					<p class="mb-16"><a class="btn-sub" href="${pageContext.request.contextPath}/login">Đăng nhập để bình luận</a></p>
				</c:if>

				<c:if test="${empty reviews}"><p>Chưa có bình luận nào.</p></c:if>

				<c:forEach var="r" items="${reviews}">
					<c:set var="mine" value="${not empty sessionScope.usr && sessionScope.usr.id == r.user_id}"/>
					<div class="cmt-item">
						<div class="cmt-head">
							<span class="cmt-user"><c:out value="${r.full_name}"/></span>
							<span class="cmt-meta">${r.rate}/5 sao, <fmt:formatDate value="${r.date}" pattern="dd/MM/yyyy HH:mm"/></span>
						</div>
						<c:choose>
							<c:when test="${mine && param.editReview == r.id}">
								<form action="${pageContext.request.contextPath}/review" method="post">
									<input type="hidden" name="action" value="update">
									<input type="hidden" name="placeId" value="${place.id}">
									<input type="hidden" name="reviewId" value="${r.id}">
									<div class="fld">
										<select class="sel" name="rate">
											<c:forEach var="s" begin="1" end="5">
												<option value="${s}" ${r.rate == s ? 'selected' : ''}>${s} sao</option>
											</c:forEach>
										</select>
									</div>
									<div class="fld">
										<textarea class="txtarea" name="content" required><c:out value="${r.content}"/></textarea>
									</div>
									<button class="btn btn-sm" type="submit">Lưu</button>
									<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${place.id}">Hủy</a>
								</form>
							</c:when>
							<c:otherwise>
								<p class="mb-8"><c:out value="${r.content}"/></p>
								<c:set var="isAdm" value="${sessionScope.usr.role == 'admin'}"/>
								<c:if test="${mine || isAdm}">
									<div class="act-row">
										<c:if test="${mine}">
											<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${place.id}&editReview=${r.id}">Sửa</a>
										</c:if>
										<form class="in-form" action="${pageContext.request.contextPath}/review" method="post"
											onsubmit="return confirm('Xóa bình luận này?');">
											<input type="hidden" name="action" value="delete">
											<input type="hidden" name="placeId" value="${place.id}">
											<input type="hidden" name="reviewId" value="${r.id}">
											<button class="btn-acc btn-sm" type="submit">Xóa</button>
										</form>
									</div>
								</c:if>
							</c:otherwise>
						</c:choose>
					</div>
				</c:forEach>
			</div>
		</div>

		<div class="box info-list">
			<div class="info-row"><span class="info-k">Địa chỉ</span><c:out value="${place.address}"/></div>
			<div class="info-row"><span class="info-k">Giờ mở cửa</span><c:out value="${place.open_hours}"/></div>
		</div>
	</div>
</div>
</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
