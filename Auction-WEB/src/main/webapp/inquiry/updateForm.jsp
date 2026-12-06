<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>문의 수정</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>문의 수정</h2>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/inquiry/update.do" method="post">
			<input type="hidden" name="no" value="${ inquiry.no }">
			<table border="1" style="width:80%;">
				<tr>
					<th width="25%">제목</th>
					<td><input type="text" name="title" size="80" maxlength="300" value="<c:out value="${ inquiry.title }" />" required></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea rows="10" cols="80" name="content" maxlength="1300" required><c:out value="${ inquiry.content }" /></textarea></td>
				</tr>
			</table>
			<br>
			<button type="submit">수  정</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/inquiry/detail.do?no=${ inquiry.no }'">취  소</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
