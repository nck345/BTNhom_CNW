<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lý di tích</title>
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
				<h1>Quản lý di tích</h1>
			</div>
			<c:if test="${not empty ok}">
				<div class="alert alert-ok"><c:out value="${ok}"/></div>
			</c:if>
			<c:if test="${not empty err}">
				<div class="alert alert-err"><c:out value="${err}"/></div>
			</c:if>

			<div class="box mb-16">
				<h3 class="mb-14">${not empty edit_place ? 'Cập nhật di tích' : 'Thêm di tích mới'}</h3>
				<form action="${pageContext.request.contextPath}/admin/places" method="post">
					<input type="hidden" name="action" value="${not empty edit_place ? 'update' : 'add'}">
					<c:if test="${not empty edit_place}">
						<input type="hidden" name="id" value="${edit_place.id}">
					</c:if>
					<div class="grid-2">
						<div class="fld">
							<label class="lbl" for="title">Tên di tích</label>
							<input class="inp" id="title" type="text" name="title" maxlength="150" value="<c:out value='${edit_place.title}'/>" required>
						</div>
						<div class="fld">
							<label class="lbl" for="catId">Nhóm</label>
							<select class="sel" id="catId" name="catId" required>
								<c:forEach var="c" items="${categories}">
									<option value="${c.id}" ${edit_place.cat_id == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
								</c:forEach>
							</select>
						</div>
					</div>
					<div class="fld">
						<label class="lbl" for="summary">Tóm tắt</label>
						<textarea class="txtarea" id="summary" name="summary" maxlength="300" required><c:out value="${edit_place.summary}"/></textarea>
					</div>
					<div class="fld">
						<label class="lbl" for="address">Địa chỉ</label>
						<input class="inp" id="address" type="text" name="address" maxlength="255" value="<c:out value='${edit_place.address}'/>" required>
					</div>
					<div class="grid-2">
						<div class="fld">
							<label class="lbl" for="open_hours">Giờ mở cửa</label>
							<input class="inp" id="open_hours" type="text" name="open_hours" maxlength="100" value="<c:out value='${edit_place.open_hours}'/>">
						</div>
						<div class="fld">
							<label class="lbl" for="image">Tên file ảnh</label>
							<input class="inp" id="image" type="text" name="image" maxlength="255" value="<c:out value='${edit_place.image}'/>">
						</div>
					</div>
					<div class="fld">
						<label><input type="checkbox" name="is_featured" ${edit_place.is_featured ? 'checked' : ''}> Nổi bật</label>
					</div>
					<div class="hero-act">
						<button class="btn" type="submit">${not empty edit_place ? 'Lưu cập nhật' : 'Thêm di tích'}</button>
						<c:if test="${not empty edit_place}">
							<a class="btn-sub" href="${pageContext.request.contextPath}/admin/places">Hủy sửa</a>
						</c:if>
					</div>
				</form>
			</div>

			<form class="bar" action="${pageContext.request.contextPath}/admin/places" method="get">
				<input class="inp" type="text" name="keyword" value="<c:out value='${param.keyword}'/>" placeholder="Tìm theo tên di tích">
				<select class="sel" name="catId">
					<option value="">Tất cả nhóm</option>
					<c:forEach var="c" items="${categories}">
						<option value="${c.id}" ${param.catId == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
					</c:forEach>
				</select>
				<button class="btn" type="submit">Tìm kiếm</button>
				<a class="btn-sub" href="${pageContext.request.contextPath}/admin/places">Đặt lại</a>
			</form>

			<div class="tbl-wrap">
				<table class="tbl">
					<thead>
						<tr><th>ID</th><th>Tên</th><th>Địa chỉ</th><th>Trạng thái</th><th>Thao tác</th></tr>
					</thead>
					<tbody>
						<c:forEach var="p" items="${places}">
							<tr>
								<td>${p.id}</td>
								<td><c:out value="${p.title}"/></td>
								<td><c:out value="${p.address}"/></td>
								<td>
									<span class="badge ${p.status ? 'badge-ok' : 'badge-err'}">${p.status ? 'Đang hiện' : 'Đã ẩn'}</span>
								</td>
								<td>
									<div class="act-row">
										<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/admin/places?edit=${p.id}">Sửa</a>
										<form class="in-form" action="${pageContext.request.contextPath}/admin/places" method="post">
											<input type="hidden" name="action" value="${p.status ? 'delete' : 'restore'}">
											<input type="hidden" name="id" value="${p.id}">
											<button class="${p.status ? 'btn-acc' : 'btn-sub'} btn-sm" type="submit">${p.status ? 'Ẩn' : 'Khôi phục'}</button>
										</form>
									</div>
								</td>
							</tr>
						</c:forEach>
						<c:if test="${empty places}">
							<tr><td colspan="5">Không tìm thấy di tích nào.</td></tr>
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