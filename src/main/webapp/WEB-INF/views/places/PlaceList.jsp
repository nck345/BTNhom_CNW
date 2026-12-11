<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sách di tích</title>
<link rel = "stylesheet" href = "${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="sec-head">
				<h1 class="sec-title">Danh sách di tích</h1>
			</div>

			<form class="bar" action="${pageContext.request.contextPath}/places" method="get">
				<input class="inp" type="text" name="keyword" placeholder="Nhập tên di tích"
					value="<c:out value='${param.keyword}'/>">
				<select class="sel" name="catId">
					<option value="">Tất cả nhóm</option>
					<c:forEach var="c" items="${categories}">
						<option value="${c.id}" ${param.catId == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
					</c:forEach>
				</select>
				
				
				<button class="btn" type="submit">Tìm kiếm</button>
			</form>

			<c:if test="${empty places}">
				<div class="alert alert-err">Không tìm thấy di tích nào.</div>
			</c:if>

			<div class="grid-3">
				<c:forEach var="p" items="${places}">
					<div class="card">
						<c:choose>
							<c:when test="${not empty p.image}">
								<img class="card-img" alt="<c:out value='${p.title}'/>"
									src="${pageContext.request.contextPath}/${fn:startsWith(p.image, 'assets/') ? p.image : 'assets/images/'.concat(p.image)}">
							</c:when>
							<c:otherwise>
								<div class="card-img card-ph"><c:out value="${p.title}"/></div>
							</c:otherwise>
						</c:choose>
						<div class="card-body">
							<h3 class="card-title"><c:out value="${p.title}"/></h3>
							<p class="card-desc"><c:out value="${p.summary}"/></p>
							<p class="card-desc"><c:out value="${p.address}"/></p>
							<div class="card-foot">
								<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/places/detail?id=${p.id}">Xem chi tiết</a>
							</div>
						</div>
					</div>
				</c:forEach>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>