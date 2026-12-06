<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>    
<link rel="stylesheet" href="${ pageContext.request.contextPath }/resources/css/board.css"/>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/resources/css/layout.css"/>    
<script>
	function addFavorite() {
		try {
			window.external.AddFavorite('http://localhost:8080${pageContext.request.contextPath}', 'KOPO 경매')
		} catch(e) {
			alert('현재 사용중인 브라우저에서는 사용할 수 없습니다 \n크롬에서는 ctrl+d를 이용해주세요')
		}
	}
</script>    
<c:set var="ctx" value="${ pageContext.request.contextPath }" />
<table border="1" style="width: 100%">
	<tr>
		<td rowspan="2" style="width: 160px; height: 45px;">
			<a href="${ ctx }/index.jsp">
				<img src="${ ctx }/resources/images/logo.png" style="width: 150px; height: 45px;">
			</a>
		</td>
		<td align="right">
			<a href="#" onclick="addFavorite()">
				즐겨찾기
			</a>
			<c:if test="${ not empty loginUser }">
				<span class="user-status">
					<span class="badge ${ loginUser.role eq 'ADMIN' ? 'badge-admin' : 'badge-active' }">
						${ loginUser.role eq 'ADMIN' ? '관리자' : '회원' }
					</span>
					<strong><c:out value="${ loginUser.name }" /></strong>(<c:out value="${ loginUser.id }" />)님 로그인 중
				</span>
			</c:if>
		</td>
	</tr>
	<tr>
		<td>
			<nav>
				<c:choose>
					<%-- 비회원 : 시작 메뉴 --%>
					<c:when test="${ empty loginUser }">
						<a href="${ ctx }/item/list.do">경매품 목록</a> |
						<a href="${ ctx }/member/joinForm.do">회원가입</a> |
						<a href="${ ctx }/member/loginForm.do">로그인</a>
					</c:when>
					<%-- 관리자 메뉴 --%>
					<c:when test="${ loginUser.role eq 'ADMIN' }">
						<a href="${ ctx }/admin/member/list.do">회원관리</a> |
						<a href="${ ctx }/admin/item/list.do">경매품/입찰관리</a> |
						<a href="${ ctx }/admin/win/list.do">낙찰관리</a> |
						<a href="${ ctx }/inquiry/list.do">고객문의관리</a> |
						<a href="${ ctx }/member/mypage.do">마이페이지</a> |
						<a href="${ ctx }/member/logout.do">로그아웃</a>
					</c:when>
					<%-- 회원 메뉴 --%>
					<c:otherwise>
						<a href="${ ctx }/item/list.do">경매품 목록</a> |
						<a href="${ ctx }/bid/myList.do">내 입찰현황</a> |
						<a href="${ ctx }/win/myList.do">낙찰 목록</a> |
						<a href="${ ctx }/inquiry/list.do">고객문의</a> |
						<a href="${ ctx }/member/mypage.do">마이페이지</a> |
						<a href="${ ctx }/member/logout.do">로그아웃</a>
					</c:otherwise>
				</c:choose>
			</nav>
		</td>
	</tr>
</table>
