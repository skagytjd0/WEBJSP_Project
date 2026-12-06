<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>로그인</h2>
		<form action="${ pageContext.request.contextPath }/member/login.do" method="post">
			<table border="1" style="width:40%;">
				<tr>
					<th width="30%">아이디</th>
					<td><input type="text" name="id" required></td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td><input type="password" name="password" required></td>
				</tr>
			</table>
			<br>
			<button type="submit">로그인</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
