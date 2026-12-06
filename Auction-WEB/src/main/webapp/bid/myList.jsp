<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>내 입찰현황</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>내 입찰 내역</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="10%">입찰번호</th>
				<th>상품명</th>
				<th width="20%">입찰 금액</th>
				<th width="20%">입찰일시</th>
			</tr>
			<c:forEach var="bid" items="${ bidList }">
				<tr>
					<td>${ bid.no }</td>
					<td>
						<a href="${ pageContext.request.contextPath }/item/detail.do?no=${ bid.itemNo }">
							<c:out value="${ bid.itemName }" />
						</a>
					</td>
					<td>${ bid.price }원</td>
					<td>${ bid.bidDate }</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty bidList }">
				<tr>
					<td colspan="4" align="center">입찰 내역이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/bid/myList.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/bid/myList.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/bid/myList.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
