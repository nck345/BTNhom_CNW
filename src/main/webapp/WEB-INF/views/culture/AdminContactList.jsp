<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Hộp thư góp ý - Quản trị</title>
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
					<div class="adm-top">
						<h1>Hộp thư góp ý liên hệ</h1>
					</div>

					<c:if test="${not empty ok}">
						<div class="alert alert-ok"><c:out value="${ok}"/></div>
					</c:if>
					<c:if test="${not empty err}">
						<div class="alert alert-err"><c:out value="${err}"/></div>
					</c:if>

					<form class="bar" action="${pageContext.request.contextPath}/admin/contacts" method="get">
						<input class="inp" type="text" name="keyword" value="<c:out value='${keyword}'/>" placeholder="Tìm theo tên người gửi, email, tiêu đề hoặc nội dung">
						<select class="sel" name="status">
							<option value="">Tất cả trạng thái</option>
							<option value="0" ${statusFilter != null && statusFilter == 0 ? 'selected' : ''}>Chờ xử lý</option>
							<option value="1" ${statusFilter != null && statusFilter == 1 ? 'selected' : ''}>Đã xử lý</option>
						</select>
						<button class="btn" type="submit">Lọc</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/admin/contacts">Đặt lại</a>
					</form>

					<div class="tbl-wrap">
						<table class="tbl">
							<thead>
								<tr>
									<th>ID</th>
									<th>Người gửi</th>
									<th>Tiêu đề &amp; Nội dung</th>
									<th>Thời gian</th>
									<th>Trạng thái</th>
									<th>Thao tác</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="c" items="${contacts}">
									<tr>
										<td>${c.id}</td>
										<td>
											<strong><c:out value="${c.fullName}"/></strong>
											<div class="cmt-meta"><c:out value="${c.email}"/></div>
										</td>
										<td>
											<strong><c:out value="${c.subject}"/></strong>
											<div class="cmt-meta"><c:out value="${c.message}"/></div>
										</td>
										<td><fmt:formatDate value="${c.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
										<td>
											<span class="badge ${c.status == 1 ? 'badge-ok' : 'badge-warn'}">
												${c.status == 1 ? 'Đã xử lý' : 'Chờ xử lý'}
											</span>
										</td>
										<td>
											<div class="act-row">
												<form class="in-form" action="${pageContext.request.contextPath}/admin/contacts" method="post">
													<input type="hidden" name="action" value="${c.status == 1 ? 'reopen' : 'resolve'}">
													<input type="hidden" name="id" value="${c.id}">
													<button class="${c.status == 1 ? 'btn-sub' : 'btn'} btn-sm" type="submit">
														${c.status == 1 ? 'Mở lại' : 'Đã xử lý'}
													</button>
												</form>
												<form class="in-form" action="${pageContext.request.contextPath}/admin/contacts" method="post" onsubmit="return confirm('Xóa góp ý này?');">
													<input type="hidden" name="action" value="delete">
													<input type="hidden" name="id" value="${c.id}">
													<button class="btn-acc btn-sm" type="submit">Xóa</button>
												</form>
											</div>
										</td>
									</tr>
								</c:forEach>
								<c:if test="${empty contacts}">
									<tr><td colspan="6">Không có góp ý nào phù hợp.</td></tr>
								</c:if>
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
