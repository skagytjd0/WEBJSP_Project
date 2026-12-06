<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>경매품 관리</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<c:set var="ctx" value="${ pageContext.request.contextPath }" />
	<section>
	<div align="center">
		<hr>
		<h2>경매품 / 입찰 관리</h2>
		<hr>
		<br>
		<table border="1" style="width:95%;">
			<tr>
				<th width="6%">번호</th>
				<th>상품명</th>
				<th width="12%">시작 가격</th>
				<th width="12%">현재 최고가</th>
				<th width="8%">입찰 수</th>
				<th width="8%">상태</th>
				<th width="11%">등록일</th>
				<th width="25%">관리</th>
			</tr>
			<c:forEach var="item" items="${ itemList }">
				<tr>
					<td>${ item.no }</td>
					<td><c:out value="${ item.name }" /></td>
					<td>${ item.startPrice }원</td>
					<td>${ item.bidCount eq 0 ? '-' : item.currentPrice }</td>
					<td>${ item.bidCount }</td>
					<td>
						<span class="badge ${ item.status eq 'ONGOING' ? 'badge-active' : (item.status eq 'CLOSED' ? 'badge-closed' : 'badge-danger') }">
							${ item.statusName }
						</span>
					</td>
					<td>${ item.regDate }</td>
					<td align="center">
						<%-- 상품별 입찰 현황 --%>
						<button type="button" onclick="location.href='${ ctx }/admin/bid/list.do?itemNo=${ item.no }'">입찰현황</button>

						<%-- 진행중인 경매만 마감/취소 가능 --%>
						<c:if test="${ item.status eq 'ONGOING' }">
							<%-- 낙찰자 선정 --%>
							<form action="${ ctx }/admin/win/select.do" method="post"
								style="display: inline;" onsubmit="return confirm('경매를 마감하고 낙찰자를 선정하시겠습니까?')">
								<input type="hidden" name="itemNo" value="${ item.no }">
								<button type="submit">마감(낙찰자 선정)</button>
							</form>
							<%-- 경매 취소 --%>
							<form action="${ ctx }/admin/item/cancel.do" method="post"
								style="display: inline;" onsubmit="return confirm('이 경매를 취소하시겠습니까?')">
								<input type="hidden" name="no" value="${ item.no }">
								<button type="submit" class="btn-danger">경매 취소</button>
							</form>
						</c:if>
					</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty itemList }">
				<tr>
					<td colspan="8" align="center">등록된 경매품이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ ctx }/admin/item/list.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ ctx }/admin/item/list.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ ctx }/admin/item/list.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
		<br>
		<button type="button" onclick="location.href='${ ctx }/admin/item/writeForm.do'">경매품 등록</button>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
