<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 정보 수정</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>회원 정보 수정</h2>
		<form action="${ pageContext.request.contextPath }/member/update.do" method="post">
			<table border="1" style="width:60%;">
				<tr>
					<th width="25%">아이디</th>
					<td><c:out value="${ member.id }" /> (변경 불가)</td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td><input type="password" name="password" maxlength="100" value="<c:out value="${ member.password }" />" required></td>
				</tr>
				<tr>
					<th>이름</th>
					<td><input type="text" name="name" maxlength="30" value="<c:out value="${ member.name }" />" required></td>
				</tr>
				<tr>
					<th>모바일</th>
					<td><input type="text" name="mobile" maxlength="20" value="<c:out value="${ member.mobile }" />"></td>
				</tr>
				<tr>
					<th>이메일</th>
					<td><input type="email" name="email" maxlength="100" size="40" value="<c:out value="${ member.email }" />"></td>
				</tr>
				<tr>
					<th>주소</th>
					<td><input type="text" name="address" maxlength="150" size="60" value="<c:out value="${ member.address }" />"></td>
				</tr>
			</table>
			<br>
			<button type="submit">수  정</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/member/mypage.do'">취  소</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
