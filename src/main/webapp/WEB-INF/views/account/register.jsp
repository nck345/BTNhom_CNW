<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Đăng ký tài khoản</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="form-box">
				<h1 class="mb-16">Đăng ký tài khoản</h1>
				<c:if test="${not empty err}">
					<div class="alert alert-err"><c:out value="${err}"/></div>
				</c:if>
				<form action="${pageContext.request.contextPath}/register" method="post">
					<div class="fld">
						<label class="lbl" for="username">Tên đăng nhập</label>
						<input class="inp" id="username" type="text" name="username" value="<c:out value='${val_usr}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="password">Mật khẩu</label>
						<input class="inp" id="password" type="password" name="password" required>
					</div>
					<div class="fld">
						<label class="lbl" for="confirm_password">Xác nhận mật khẩu</label>
						<input class="inp" id="confirm_password" type="password" name="confirm_password" required>
					</div>
					<div class="fld">
						<label class="lbl" for="fname">Họ và tên</label>
						<input class="inp" id="fname" type="text" name="fname" value="<c:out value='${val_fname}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="email">Email</label>
						<input class="inp" id="email" type="email" name="email" value="<c:out value='${val_email}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="phone">Số điện thoại</label>
						<input class="inp" id="phone" type="text" name="phone" value="<c:out value='${val_phone}'/>">
					</div>
					<div class="fld">
						<label class="lbl" for="addr">Địa chỉ</label>
						<input class="inp" id="addr" type="text" name="addr" value="<c:out value='${val_addr}'/>">
					</div>
					<div class="hero-act">
						<button class="btn" type="submit">Đăng ký</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/login">Đã có tài khoản</a>
					</div>
				</form>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>