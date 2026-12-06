<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>경매품 등록</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>경매품 등록</h2>
		<form action="${ pageContext.request.contextPath }/admin/item/write.do" method="post">
			<table border="1" style="width:80%;">
				<tr>
					<th width="25%">상품명</th>
					<td><input type="text" name="name" size="80" maxlength="100" required></td>
				</tr>
				<tr>
					<th>설명</th>
					<td><textarea rows="8" cols="80" name="description" maxlength="1300"></textarea></td>
				</tr>
				<tr>
					<th>시작 가격</th>
					<td><input type="number" name="startPrice" min="1" max="2000000000" required>원</td>
				</tr>
			</table>
			<br>
			<button type="submit">등  록</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/admin/item/list.do'">취  소</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
