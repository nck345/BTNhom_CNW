<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Kiểm duyệt bình luận</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
<section class="sec">
<div class="wrap">
	<div class="adm-wrap">
		<jsp:include page="/WEB-INF/views/shared/admin_sidebar.jsp"/>
		<div class="adm-main">
			<div class="adm-top"><h1>Kiểm duyệt bình luận</h1></div>
			<c:if test="${not empty ok}"><div class="alert alert-ok"><c:out value="${ok}"/></div></c:if>
			<c:if test="${not empty err}"><div class="alert alert-err"><c:out value="${err}"/></div></c:if>
			<div class="tbl-wrap">
				<table class="tbl">
					<thead>
						<tr><th>Người viết</th><th>Di tích (ID)</th><th>Sao</th><th>Nội dung</th><th>Ngày</th><th>Trạng thái</th><th>Thao tác</th></tr>
					</thead>
					<tbody>
						<c:forEach var="r" items="${reviews}">
							<tr>
								<td><c:out value="${r.full_name}"/></td>
								<td>${r.place_id}</td>
								<td>${r.rate}</td>
								<td><c:out value="${r.content}"/></td>
								<td><fmt:formatDate value="${r.date}" pattern="dd/MM/yyyy HH:mm"/></td>
								<td><span class="badge ${r.status ? 'badge-ok' : 'badge-err'}">${r.status ? 'Đang hiện' : 'Đã ẩn'}</span></td>
								<td>
									<form class="in-form" action="${pageContext.request.contextPath}/admin/comments" method="post">
										<input type="hidden" name="action" value="${r.status ? 'hide' : 'show'}">
										<input type="hidden" name="id" value="${r.id}">
										<button class="${r.status ? 'btn-acc' : 'btn-sub'} btn-sm" type="submit">${r.status ? 'Ẩn' : 'Hiện'}</button>
									</form>
								</td>
							</tr>
						</c:forEach>
						<c:if test="${empty reviews}"><tr><td colspan="7">Chưa có bình luận nào.</td></tr></c:if>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>
</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
