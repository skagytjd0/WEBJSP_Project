<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>낙찰 목록</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>내 낙찰 목록</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="10%">낙찰번호</th>
				<th>상품명</th>
				<th width="20%">결제할 금액</th>
				<th width="15%">결제 상태</th>
				<th width="15%">낙찰일</th>
			</tr>
			<c:forEach var="win" items="${ winList }">
				<tr>
					<td>${ win.no }</td>
					<td><c:out value="${ win.itemName }" /></td>
					<td>${ win.price }원</td>
					<td>
						<span class="badge ${ win.paid eq 'Y' ? 'badge-active' : 'badge-wait' }">
							${ win.paidName }
						</span>
					</td>
					<td>${ win.winDate }</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty winList }">
				<tr>
					<td colspan="5" align="center">낙찰받은 상품이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/win/myList.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/win/myList.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/win/myList.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
