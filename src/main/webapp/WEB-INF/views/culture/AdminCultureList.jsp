<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Quản lý bài viết văn hóa - Quản trị</title>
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
						<h1>Quản lý bài viết văn hóa</h1>
					</div>

					<c:if test="${not empty ok}">
						<div class="alert alert-ok"><c:out value="${ok}"/></div>
					</c:if>
					<c:if test="${not empty err}">
						<div class="alert alert-err"><c:out value="${err}"/></div>
					</c:if>

					<div class="box mb-16">
						<h3 class="mb-14">${not empty editPost ? 'Cập nhật bài viết văn hóa' : 'Thêm bài viết văn hóa mới'}</h3>
						<form action="${pageContext.request.contextPath}/admin/culture" method="post">
							<input type="hidden" name="action" value="${not empty editPost ? 'update' : 'add'}">
							<c:if test="${not empty editPost}">
								<input type="hidden" name="id" value="${editPost.id}">
							</c:if>
							<div class="grid-2">
								<div class="fld">
									<label class="lbl" for="title">Tiêu đề bài viết</label>
									<input class="inp" id="title" type="text" name="title" maxlength="150" value="<c:out value='${editPost.title}'/>" required>
								</div>
								<div class="fld">
									<label class="lbl" for="catId">Danh mục văn hóa</label>
									<select class="sel" id="catId" name="catId" required>
										<c:forEach var="c" items="${categories}">
											<option value="${c.id}" ${editPost.catId == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
										</c:forEach>
									</select>
								</div>
							</div>
							<div class="fld">
								<label class="lbl" for="summary">Tóm tắt nội dung</label>
								<textarea class="txtarea" id="summary" name="summary" maxlength="300" required><c:out value="${editPost.summary}"/></textarea>
							</div>
							<div class="grid-2">
								<div class="fld">
									<label class="lbl" for="address">Địa điểm / Khu vực</label>
									<input class="inp" id="address" type="text" name="address" maxlength="255" value="<c:out value='${editPost.address}'/>" placeholder="Ví dụ: Phường Thanh Hà, Hội An">
								</div>
								<div class="fld">
									<label class="lbl" for="image">Đường dẫn ảnh (từ gốc web, tùy chọn)</label>
									<input class="inp" id="image" type="text" name="image" maxlength="255" value="<c:out value='${editPost.image}'/>" placeholder="Ví dụ: assets/images/culture/thanhha.jpg">
								</div>
							</div>
							<div class="fld">
								<label><input type="checkbox" name="is_featured" ${editPost.featured ? 'checked' : ''}> Hiển thị nổi bật trên trang chủ</label>
							</div>
							<div class="hero-act">
								<button class="btn" type="submit">${not empty editPost ? 'Lưu cập nhật' : 'Thêm bài viết'}</button>
								<c:if test="${not empty editPost}">
									<a class="btn-sub" href="${pageContext.request.contextPath}/admin/culture">Hủy sửa</a>
								</c:if>
							</div>
						</form>
					</div>

					<form class="bar" action="${pageContext.request.contextPath}/admin/culture" method="get">
						<input class="inp" type="text" name="keyword" value="<c:out value='${keyword}'/>" placeholder="Tìm theo tiêu đề, mô tả hoặc địa điểm">
						<select class="sel" name="catId">
							<option value="0">Tất cả danh mục văn hóa</option>
							<c:forEach var="c" items="${categories}">
								<option value="${c.id}" ${catId == c.id ? 'selected' : ''}><c:out value="${c.name}"/></option>
							</c:forEach>
						</select>
						<button class="btn" type="submit">Tìm kiếm</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/admin/culture">Đặt lại</a>
					</form>

					<div class="tbl-wrap">
						<table class="tbl">
							<thead>
								<tr>
									<th>ID</th>
									<th>Tiêu đề</th>
									<th>Danh mục</th>
									<th>Nổi bật</th>
									<th>Trạng thái</th>
									<th>Thao tác</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="p" items="${posts}">
									<tr>
										<td>${p.id}</td>
										<td>
											<strong><c:out value="${p.title}"/></strong>
											<c:if test="${not empty p.address}">
												<div class="cmt-meta"><c:out value="${p.address}"/></div>
											</c:if>
										</td>
										<td><c:out value="${p.catName}"/></td>
										<td>${p.featured ? 'Có' : 'Không'}</td>
										<td>
											<span class="badge ${p.status ? 'badge-ok' : 'badge-err'}">${p.status ? 'Đang hiện' : 'Đã ẩn'}</span>
										</td>
										<td>
											<div class="act-row">
												<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/admin/culture?edit=${p.id}">Sửa</a>
												<form class="in-form" action="${pageContext.request.contextPath}/admin/culture" method="post">
													<input type="hidden" name="action" value="${p.status ? 'hide' : 'restore'}">
													<input type="hidden" name="id" value="${p.id}">
													<button class="btn-sub btn-sm" type="submit">${p.status ? 'Ẩn' : 'Hiện'}</button>
												</form>
												<form class="in-form" action="${pageContext.request.contextPath}/admin/culture" method="post" onsubmit="return confirm('Xóa vĩnh viễn bài viết này?');">
													<input type="hidden" name="action" value="delete">
													<input type="hidden" name="id" value="${p.id}">
													<button class="btn-acc btn-sm" type="submit">Xóa</button>
												</form>
											</div>
										</td>
									</tr>
								</c:forEach>
								<c:if test="${empty posts}">
									<tr><td colspan="6">Không tìm thấy bài viết văn hóa nào.</td></tr>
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
