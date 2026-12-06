<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 관리</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>전체 회원 목록</h2>
		<hr>
		<br>
		<table border="1" style="width:95%;">
			<tr>
				<th>아이디</th>
				<th>이름</th>
				<th>모바일</th>
				<th>이메일</th>
				<th>주소</th>
				<th>가입일</th>
				<th>상태</th>
				<th width="15%">관리</th>
			</tr>
			<c:forEach var="member" items="${ memberList }">
				<tr>
					<td><c:out value="${ member.id }" /></td>
					<td><c:out value="${ member.name }" /></td>
					<td><c:out value="${ member.mobile }" /></td>
					<td><c:out value="${ member.email }" /></td>
					<td><c:out value="${ member.address }" /></td>
					<td>${ member.regDate }</td>
					<td>
						<c:choose>
							<c:when test="${ member.role eq 'ADMIN' }">
								<span class="badge badge-admin">관리자</span>
							</c:when>
							<c:when test="${ member.status eq 'ACTIVE' }">
								<span class="badge badge-active">${ member.statusName }</span>
							</c:when>
							<c:when test="${ member.status eq 'BANNED' }">
								<span class="badge badge-danger">${ member.statusName }</span>
							</c:when>
							<c:otherwise>
								<span class="badge badge-closed">${ member.statusName }</span>
							</c:otherwise>
						</c:choose>
					</td>
					<td align="center">
						<%-- 관리자 계정은 수정/추방 대상이 아님 --%>
						<c:if test="${ member.role eq 'USER' }">
							<form action="${ pageContext.request.contextPath }/admin/member/updateForm.do" method="get" style="display: inline;">
								<input type="hidden" name="id" value="<c:out value="${ member.id }" />">
								<button type="submit">수정</button>
							</form>
							<c:if test="${ member.status eq 'ACTIVE' }">
								<form action="${ pageContext.request.contextPath }/admin/member/ban.do" method="post"
									style="display: inline;" onsubmit="return confirm('이 회원을 추방하시겠습니까?')">
									<input type="hidden" name="id" value="<c:out value="${ member.id }" />">
									<button type="submit" class="btn-danger">추방</button>
								</form>
							</c:if>
						</c:if>
					</td>
				</tr>
			</c:forEach>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/admin/member/list.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/admin/member/list.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/admin/member/list.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
