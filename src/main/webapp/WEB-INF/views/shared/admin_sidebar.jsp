<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<aside class="adm-side">
	<div class="adm-grp">Quản lý hệ thống</div>
	<a class="adm-link ${adm_tab=='users'?'act':''}" href="${pageContext.request.contextPath}/admin/users">Tài khoản người dùng</a>
	<a class="adm-link ${adm_tab=='categories'?'act':''}" href="${pageContext.request.contextPath}/admin/categories">Danh mục phân loại</a>
	<div class="adm-grp">Di tích và bình luận</div>
	<a class="adm-link ${adm_tab=='places'?'act':''}" href="${pageContext.request.contextPath}/admin/places">Quản lý di tích</a>
	<a class="adm-link ${adm_tab=='comments'?'act':''}" href="${pageContext.request.contextPath}/admin/comments">Kiểm duyệt bình luận</a>
	<div class="adm-grp">Văn hóa và phản hồi</div>
	<a class="adm-link ${adm_tab=='culture'?'act':''}" href="${pageContext.request.contextPath}/admin/culture">Bài viết văn hóa</a>
	<a class="adm-link ${adm_tab=='contacts'?'act':''}" href="${pageContext.request.contextPath}/admin/contacts">Hộp thư góp ý</a>
</aside>