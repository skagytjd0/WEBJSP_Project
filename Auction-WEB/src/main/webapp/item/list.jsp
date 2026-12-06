<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>경매품 목록</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>진행중인 경매</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="7%">번호</th>
				<th>상품명</th>
				<th width="15%">시작 가격</th>
				<th width="15%">현재 최고가</th>
				<th width="10%">입찰 수</th>
				<th width="15%">등록일</th>
			</tr>
			<c:forEach var="item" items="${ itemList }">
				<tr>
					<td>${ item.no }</td>
					<td>
						<a href="${ pageContext.request.contextPath }/item/detail.do?no=${ item.no }">
							<c:out value="${ item.name }" />
						</a>
					</td>
					<td>${ item.startPrice }원</td>
					<td>
						<c:choose>
							<c:when test="${ item.bidCount eq 0 }">입찰 없음</c:when>
							<c:otherwise>${ item.currentPrice }원</c:otherwise>
						</c:choose>
					</td>
					<td>${ item.bidCount }</td>
					<td>${ item.regDate }</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty itemList }">
				<tr>
					<td colspan="6" align="center">진행중인 경매가 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/item/list.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/item/list.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/item/list.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
