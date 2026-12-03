<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Quản lý tài khoản</title>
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
						<h1>Quản lý tài khoản</h1>
					</div>
					<c:if test="${not empty ok}">
						<div class="alert alert-ok"><c:out value="${ok}"/></div>
					</c:if>
					<c:if test="${not empty err}">
						<div class="alert alert-err"><c:out value="${err}"/></div>
					</c:if>
					<form class="bar" action="${pageContext.request.contextPath}/admin/users" method="get">
						<input class="inp" type="text" name="kw" value="<c:out value='${kw}'/>" placeholder="Tìm tên đăng nhập, họ tên hoặc email">
						<select class="sel" name="role">
							<option value="">Tất cả vai trò</option>
							<option value="user" ${role=='user'?'selected':''}>Thành viên</option>
							<option value="admin" ${role=='admin'?'selected':''}>Quản trị viên</option>
						</select>
						<button class="btn" type="submit">Lọc</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/admin/users">Đặt lại</a>
					</form>
					<div class="tbl-wrap">
						<table class="tbl">
							<thead>
								<tr>
									<th>ID</th>
									<th>Tài khoản</th>
									<th>Họ và tên</th>
									<th>Email</th>
									<th>Vai trò</th>
									<th>Trạng thái</th>
									<th>Thao tác</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="u" items="${usr_lst}">
									<tr>
										<td>${u.id}</td>
										<td><c:out value="${u.username}"/></td>
										<td><c:out value="${u.fname}"/></td>
										<td><c:out value="${u.email}"/></td>
										<td>
											<span class="badge ${u.role=='admin'?'badge-warn':'badge-ok'}"><c:out value="${u.role}"/></span>
										</td>
										<td>
											<span class="badge ${u.status==1?'badge-ok':'badge-err'}"><c:out value="${u.status==1?'Hoạt động':'Đã khóa'}"/></span>
										</td>
										<td>
											<div class="act-row">
												<c:choose>
													<c:when test="${u.id==sessionScope.usr.id}">
														<span class="cmt-meta">Đang đăng nhập</span>
													</c:when>
													<c:otherwise>
														<form class="in-form" action="${pageContext.request.contextPath}/admin/users" method="post">
															<input type="hidden" name="act" value="status">
															<input type="hidden" name="id" value="${u.id}">
															<input type="hidden" name="status" value="${u.status==1?0:1}">
															<button class="${u.status==1?'btn-acc':'btn'} btn-sm" type="submit"><c:out value="${u.status==1?'Khóa':'Mở khóa'}"/></button>
														</form>
														<form class="in-form" action="${pageContext.request.contextPath}/admin/users" method="post">
															<input type="hidden" name="act" value="role">
															<input type="hidden" name="id" value="${u.id}">
															<input type="hidden" name="role" value="${u.role=='admin'?'user':'admin'}">
															<button class="btn-sub btn-sm" type="submit"><c:out value="${u.role=='admin'?'Hạ user':'Cấp admin'}"/></button>
														</form>
													</c:otherwise>
												</c:choose>
											</div>
										</td>
									</tr>
								</c:forEach>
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