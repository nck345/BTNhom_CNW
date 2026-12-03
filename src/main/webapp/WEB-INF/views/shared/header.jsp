<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<header class="hdr">
	<div class="wrap hdr-in">
		<a class="brand" href="${pageContext.request.contextPath}/home">Hội An Di Sản</a>
		<nav class="nav">
			<a class="nav-a ${nav_act=='home'?'act':''}" href="${pageContext.request.contextPath}/home">Trang chủ</a>
			<a class="nav-a ${nav_act=='history'?'act':''}" href="${pageContext.request.contextPath}/places/history">Lịch sử</a>
			<a class="nav-a ${nav_act=='places'?'act':''}" href="${pageContext.request.contextPath}/places">Di tích</a>
			<a class="nav-a ${nav_act=='culture'?'act':''}" href="${pageContext.request.contextPath}/culture">Văn hóa</a>
			<c:if test="${not empty sessionScope.usr}">
				<a class="nav-a ${nav_act=='fav'?'act':''}" href="${pageContext.request.contextPath}/culture/favorites">Yêu thích</a>
			</c:if>
			<a class="nav-a ${nav_act=='contact'?'act':''}" href="${pageContext.request.contextPath}/culture/contact">Liên hệ</a>
		</nav>
		<div class="hdr-act">
			<c:choose>
				<c:when test="${empty sessionScope.usr}">
					<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/login">Đăng nhập</a>
					<a class="btn btn-sm" href="${pageContext.request.contextPath}/register">Đăng ký</a>
				</c:when>
				<c:otherwise>
					<span class="nav-usr"><c:out value="${sessionScope.usr.fname}"/></span>
					<c:if test="${sessionScope.usr.role=='admin'}">
						<a class="btn-acc btn-sm" href="${pageContext.request.contextPath}/admin/users">Quản trị</a>
					</c:if>
					<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/profile">Hồ sơ</a>
					<a class="btn-sub btn-sm" href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
</header>