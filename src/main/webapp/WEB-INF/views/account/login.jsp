<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Đăng nhập</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="form-box">
				<h1 class="mb-16">Đăng nhập</h1>
				<c:if test="${param.reg=='ok'}">
					<div class="alert alert-ok">Đăng ký tài khoản thành công, vui lòng đăng nhập.</div>
				</c:if>
				<c:if test="${not empty err}">
					<div class="alert alert-err"><c:out value="${err}"/></div>
				</c:if>
				<form action="${pageContext.request.contextPath}/login" method="post">
					<div class="fld">
						<label class="lbl" for="username">Tên đăng nhập</label>
						<input class="inp" id="username" type="text" name="username" value="<c:out value='${val_usr}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="password">Mật khẩu</label>
						<input class="inp" id="password" type="password" name="password" required>
					</div>
					<div class="hero-act">
						<button class="btn" type="submit">Đăng nhập</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/register">Tạo tài khoản</a>
					</div>
				</form>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>