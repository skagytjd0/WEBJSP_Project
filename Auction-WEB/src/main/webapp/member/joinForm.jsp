<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>회원가입</h2>
		<form action="${ pageContext.request.contextPath }/member/join.do" method="post">
			<table border="1" style="width:60%;">
				<tr>
					<th width="25%">아이디</th>
					<td><input type="text" name="id" maxlength="50" required></td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td><input type="password" name="password" maxlength="100" required></td>
				</tr>
				<tr>
					<th>이름</th>
					<td><input type="text" name="name" maxlength="30" required></td>
				</tr>
				<tr>
					<th>모바일</th>
					<td><input type="text" name="mobile" maxlength="20" placeholder="010-0000-0000"></td>
				</tr>
				<tr>
					<th>이메일</th>
					<td><input type="email" name="email" maxlength="100" size="40"></td>
				</tr>
				<tr>
					<th>주소</th>
					<td><input type="text" name="address" maxlength="150" size="60"></td>
				</tr>
			</table>
			<br>
			<button type="submit">가  입</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
