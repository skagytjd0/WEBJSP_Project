<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>문의 등록</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>문의 등록</h2>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/inquiry/write.do" method="post">
			<table border="1" style="width:80%;">
				<tr>
					<th width="25%">제목</th>
					<td><input type="text" name="title" size="80" maxlength="300" required></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea rows="10" cols="80" name="content" maxlength="1300" required></textarea></td>
				</tr>
			</table>
			<br>
			<button type="submit">등  록</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
