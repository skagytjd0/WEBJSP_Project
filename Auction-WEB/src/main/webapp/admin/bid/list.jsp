<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품별 입찰 현황</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>상품별 입찰 현황</h2>
		<hr>
		<br>
		<p>
			[${ item.no }] <c:out value="${ item.name }" />
			/ 시작 가격 ${ item.startPrice }원 / 상태 : ${ item.statusName }
		</p>
		<%-- 입찰 금액 내림차순 --%>
		<table border="1" style="width:80%;">
			<tr>
				<th width="12%">입찰번호</th>
				<th>입찰자</th>
				<th width="20%">입찰 금액</th>
				<th width="22%">입찰일시</th>
				<th width="15%">관리</th>
			</tr>
			<c:forEach var="bid" items="${ bidList }">
				<tr>
					<td>${ bid.no }</td>
					<td><c:out value="${ bid.memberId }" /></td>
					<td>${ bid.price }원</td>
					<td>${ bid.bidDate }</td>
					<td align="center">
						<%-- 입찰 취소 : 이미 마감된 경매의 입찰은 지우지 않음 --%>
						<c:if test="${ item.status eq 'ONGOING' }">
							<form action="${ pageContext.request.contextPath }/admin/bid/delete.do" method="post"
								onsubmit="return confirm('이 입찰을 취소(삭제)하시겠습니까?')">
								<input type="hidden" name="no" value="${ bid.no }">
								<input type="hidden" name="itemNo" value="${ item.no }">
								<button type="submit" class="btn-danger">입찰 취소</button>
							</form>
						</c:if>
					</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty bidList }">
				<tr>
					<td colspan="5" align="center">입찰 기록이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/admin/bid/list.do?itemNo=${ item.no }&page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/admin/bid/list.do?itemNo=${ item.no }&page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/admin/bid/list.do?itemNo=${ item.no }&page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
		<br>
		<a href="${ pageContext.request.contextPath }/admin/item/list.do">경매품 관리로</a>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
