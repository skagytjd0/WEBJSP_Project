<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>마이페이지</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>회원 정보 조회</h2>
		<table border="1" style="width:60%;">
			<tr>
				<th width="25%">아이디</th>
				<td><c:out value="${ member.id }" /></td>
			</tr>
			<tr>
				<th>비밀번호</th>
				<td><c:out value="${ member.password }" /></td>
			</tr>
			<tr>
				<th>이름</th>
				<td><c:out value="${ member.name }" /></td>
			</tr>
			<tr>
				<th>모바일</th>
				<td><c:out value="${ member.mobile }" /></td>
			</tr>
			<tr>
				<th>이메일</th>
				<td><c:out value="${ member.email }" /></td>
			</tr>
			<tr>
				<th>주소</th>
				<td><c:out value="${ member.address }" /></td>
			</tr>
			<tr>
				<th>가입일</th>
				<td>${ member.regDate }</td>
			</tr>
		</table>
		<br>
		<button type="button" onclick="location.href='${ pageContext.request.contextPath }/member/updateForm.do'">회원 정보 수정</button>

		<%-- 회원 탈퇴는 일반 회원에게만 보임 --%>
		<c:if test="${ loginUser.role eq 'USER' }">
			<form action="${ pageContext.request.contextPath }/member/withdraw.do" method="post"
				style="display: inline;" onsubmit="return confirm('정말 탈퇴하시겠습니까?')">
				<button type="submit" class="btn-danger">회원 탈퇴</button>
			</form>
		</c:if>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
