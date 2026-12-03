<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Đổi mật khẩu</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="form-box">
				<h1 class="mb-16">Đổi mật khẩu</h1>
				<c:if test="${not empty ok}">
					<div class="alert alert-ok"><c:out value="${ok}"/></div>
				</c:if>
				<c:if test="${not empty err}">
					<div class="alert alert-err"><c:out value="${err}"/></div>
				</c:if>
				<form action="${pageContext.request.contextPath}/password" method="post">
					<div class="fld">
						<label class="lbl" for="old_password">Mật khẩu hiện tại</label>
						<input class="inp" id="old_password" type="password" name="old_password" required>
					</div>
					<div class="fld">
						<label class="lbl" for="new_password">Mật khẩu mới</label>
						<input class="inp" id="new_password" type="password" name="new_password" required>
					</div>
					<div class="fld">
						<label class="lbl" for="confirm_password">Xác nhận mật khẩu mới</label>
						<input class="inp" id="confirm_password" type="password" name="confirm_password" required>
					</div>
					<div class="hero-act">
						<button class="btn" type="submit">Cập nhật mật khẩu</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/profile">Quay lại hồ sơ</a>
					</div>
				</form>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>