<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Hồ sơ cá nhân</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="form-box">
				<div class="sec-head">
					<h1>Hồ sơ cá nhân</h1>
					<span class="badge badge-ok"><c:out value="${acc.role=='admin'?'Quản trị viên':'Thành viên'}"/></span>
				</div>
				<c:if test="${not empty ok}">
					<div class="alert alert-ok"><c:out value="${ok}"/></div>
				</c:if>
				<c:if test="${not empty err}">
					<div class="alert alert-err"><c:out value="${err}"/></div>
				</c:if>
				<form action="${pageContext.request.contextPath}/profile" method="post">
					<div class="fld">
						<label class="lbl" for="username">Tên đăng nhập</label>
						<input class="inp" id="username" type="text" value="<c:out value='${acc.username}'/>" readonly>
					</div>
					<div class="fld">
						<label class="lbl" for="fname">Họ và tên</label>
						<input class="inp" id="fname" type="text" name="fname" value="<c:out value='${acc.fname}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="email">Email</label>
						<input class="inp" id="email" type="email" name="email" value="<c:out value='${acc.email}'/>" required>
					</div>
					<div class="fld">
						<label class="lbl" for="phone">Số điện thoại</label>
						<input class="inp" id="phone" type="text" name="phone" value="<c:out value='${acc.phone}'/>">
					</div>
					<div class="fld">
						<label class="lbl" for="addr">Địa chỉ</label>
						<input class="inp" id="addr" type="text" name="addr" value="<c:out value='${acc.addr}'/>">
					</div>
					<div class="hero-act">
						<button class="btn" type="submit">Lưu thay đổi</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/password">Đổi mật khẩu</a>
					</div>
				</form>
			</div>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>