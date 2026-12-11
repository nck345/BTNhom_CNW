<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Liên hệ góp ý - Khu Di Tích Hội An</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/common.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>
<main>
	<section class="sec">
		<div class="wrap">
			<div class="sec-head">
				<div>
					<h1 class="sec-title">Liên hệ &amp; Góp ý</h1>
					<p class="cmt-meta">Gửi phản hồi về thông tin di tích, văn hóa, ẩm thực hoặc đề xuất cải thiện website.</p>
				</div>
			</div>

			<c:if test="${not empty ok}">
				<div class="alert alert-ok"><c:out value="${ok}"/></div>
			</c:if>
			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>

			<div class="split">
				<div class="box">
					<h2 class="mb-14">Gửi góp ý mới</h2>
					<form action="${pageContext.request.contextPath}/culture/contact" method="post">
						<div class="grid-2">
							<div class="fld">
								<label class="lbl" for="fullName">Họ và tên</label>
								<input class="inp" id="fullName" type="text" name="fullName" maxlength="100"
									value="<c:out value='${not empty sessionScope.usr ? sessionScope.usr.fname : ""}'/>" required>
							</div>
							<div class="fld">
								<label class="lbl" for="email">Email liên hệ</label>
								<input class="inp" id="email" type="email" name="email" maxlength="100"
									value="<c:out value='${not empty sessionScope.usr ? sessionScope.usr.email : ""}'/>" required>
							</div>
						</div>
						<div class="fld">
							<label class="lbl" for="subject">Tiêu đề góp ý</label>
							<input class="inp" id="subject" type="text" name="subject" maxlength="150" placeholder="Ví dụ: Góp ý thông tin giờ mở cửa hoặc bổ sung bài viết" required>
						</div>
						<div class="fld">
							<label class="lbl" for="message">Nội dung chi tiết</label>
							<textarea class="txtarea" id="message" name="message" maxlength="500" placeholder="Nhập nội dung góp ý tối đa 500 ký tự..." required></textarea>
						</div>
						<button class="btn" type="submit">Gửi góp ý</button>
					</form>
				</div>

				<aside class="box">
					<h3 class="mb-14">Thông tin hỗ trợ</h3>
					<div class="info-list">
						<div class="info-row">
							<span class="info-k">Đơn vị quản lý</span>
							<span>Ban Quản lý Di sản Phố cổ Hội An</span>
						</div>
						<div class="info-row">
							<span class="info-k">Địa chỉ</span>
							<span>Phường Minh An, Thành phố Hội An, Quảng Nam</span>
						</div>
						<div class="info-row">
							<span class="info-k">Theo dõi phản hồi</span>
							<c:choose>
								<c:when test="${not empty sessionScope.usr}">
									<span>Các góp ý bạn gửi khi đang đăng nhập sẽ hiển thị trạng thái xử lý ngay bên dưới.</span>
								</c:when>
								<c:otherwise>
									<span>Bạn có thể <a href="${pageContext.request.contextPath}/login"><strong>đăng nhập</strong></a> để theo dõi trạng thái xử lý góp ý của mình.</span>
								</c:otherwise>
							</c:choose>
						</div>
					</div>
				</aside>
			</div>

			<c:if test="${not empty sessionScope.usr}">
				<div class="sec-head mt-16">
					<h2 class="sec-title">Lịch sử góp ý đã gửi của bạn</h2>
				</div>
				<div class="tbl-wrap">
					<table class="tbl">
						<thead>
							<tr>
								<th>Thời gian</th>
								<th>Tiêu đề</th>
								<th>Nội dung</th>
								<th>Trạng thái</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="c" items="${myContacts}">
								<tr>
									<td><fmt:formatDate value="${c.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
									<td><strong><c:out value="${c.subject}"/></strong></td>
									<td><c:out value="${c.message}"/></td>
									<td>
										<span class="badge ${c.status == 1 ? 'badge-ok' : 'badge-warn'}">
											${c.status == 1 ? 'Đã xử lý' : 'Chờ xử lý'}
										</span>
									</td>
								</tr>
							</c:forEach>
							<c:if test="${empty myContacts}">
								<tr><td colspan="4">Bạn chưa gửi góp ý nào từ tài khoản này.</td></tr>
							</c:if>
						</tbody>
					</table>
				</div>
			</c:if>
		</div>
	</section>
</main>
<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
</body>
</html>
