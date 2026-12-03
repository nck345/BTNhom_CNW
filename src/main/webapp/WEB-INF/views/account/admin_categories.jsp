<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<title>Quản lý danh mục</title>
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
						<h1>Quản lý danh mục</h1>
					</div>
					<c:if test="${not empty ok}">
						<div class="alert alert-ok"><c:out value="${ok}"/></div>
					</c:if>
					<c:if test="${not empty err}">
						<div class="alert alert-err"><c:out value="${err}"/></div>
					</c:if>
					<div class="box mb-16">
						<h3 class="mb-14"><c:out value="${not empty edit_cat?'Cập nhật danh mục':'Thêm danh mục mới'}"/></h3>
						<form action="${pageContext.request.contextPath}/admin/categories" method="post">
							<input type="hidden" name="act" value="${not empty edit_cat?'upd':'add'}">
							<c:if test="${not empty edit_cat}">
								<input type="hidden" name="id" value="${edit_cat.id}">
							</c:if>
							<div class="grid-2">
								<div class="fld">
									<label class="lbl" for="c_name">Tên danh mục</label>
									<input class="inp" id="c_name" type="text" name="name" value="<c:out value='${edit_cat.name}'/>" required>
								</div>
								<div class="fld">
									<label class="lbl" for="c_type">Nhóm áp dụng</label>
									<select class="sel" id="c_type" name="type">
										<option value="place" ${edit_cat.type=='place'?'selected':''}>Di tích</option>
										<option value="culture" ${edit_cat.type=='culture'?'selected':''}>Văn hóa và Ẩm thực</option>
									</select>
								</div>
							</div>
							<div class="fld">
								<label class="lbl" for="c_des">Mô tả</label>
								<input class="inp" id="c_des" type="text" name="des" value="<c:out value='${edit_cat.des}'/>">
							</div>
							<div class="hero-act">
								<button class="btn" type="submit"><c:out value="${not empty edit_cat?'Lưu cập nhật':'Thêm danh mục'}"/></button>
								<c:if test="${not empty edit_cat}">
									<a class="btn-sub" href="${pageContext.request.contextPath}/admin/categories">Hủy sửa</a>
								</c:if>
							</div>
						</form>
					</div>
					<form class="bar" action="${pageContext.request.contextPath}/admin/categories" method="get">
						<input class="inp" type="text" name="kw" value="<c:out value='${kw}'/>" placeholder="Tìm theo tên hoặc mô tả danh mục">
						<select class="sel" name="type">
							<option value="">Tất cả nhóm</option>
							<option value="place" ${type=='place'?'selected':''}>Di tích</option>
							<option value="culture" ${type=='culture'?'selected':''}>Văn hóa và Ẩm thực</option>
						</select>
						<button class="btn" type="submit">Tìm kiếm</button>
						<a class="btn-sub" href="${pageContext.request.contextPath}/admin/categories">Đặt lại</a>
					</form>
					<div class="tbl-wrap">
						<table class="tbl">
							<thead>
								<tr>
									<th>ID</th>
									<th>Tên danh mục</th>
									<th>Nhóm</th>
									<th>Mô tả</th>
									<th>Thao tác</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="c" items="${cat_lst}">
									<tr>
										<td>${c.id}</td>
										<td><c:out value="${c.name}"/></td>
										<td>
											<span class="badge ${c.type=='place'?'badge-ok':'badge-warn'}"><c:out value="${c.type=='place'?'Di tích':'Văn hóa'}"/></span>
										</td>
										<td><c:out value="${c.des}"/></td>
										<td>
											<div class="act-row">
												<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/admin/categories?edit=${c.id}">Sửa</a>
												<form class="in-form" action="${pageContext.request.contextPath}/admin/categories" method="post">
													<input type="hidden" name="act" value="del">
													<input type="hidden" name="id" value="${c.id}">
													<button class="btn-acc btn-sm" type="submit">Xóa</button>
												</form>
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