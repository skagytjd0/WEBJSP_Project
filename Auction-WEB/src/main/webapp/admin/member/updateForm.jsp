<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 정보 관리</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<h2>회원 상태 및 정보 관리</h2>
		<form action="${ pageContext.request.contextPath }/admin/member/update.do" method="post">
			<input type="hidden" name="id" value="<c:out value="${ member.id }" />">
			<table border="1" style="width:60%;">
				<tr>
					<th width="25%">아이디</th>
					<td><c:out value="${ member.id }" /></td>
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
				<tr>
					<th>상태</th>
					<td>
						<select name="status">
							<option value="ACTIVE" ${ member.status eq 'ACTIVE' ? 'selected' : '' }>정상</option>
							<option value="BANNED" ${ member.status eq 'BANNED' ? 'selected' : '' }>추방</option>
							<option value="LEFT" ${ member.status eq 'LEFT' ? 'selected' : '' }>탈퇴</option>
						</select>
					</td>
				</tr>
			</table>
			<br>
			<button type="submit">수  정</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/admin/member/list.do'">취  소</button>
		</form>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
