<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>낙찰 관리</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<c:set var="ctx" value="${ pageContext.request.contextPath }" />
	<section>
	<div align="center">
		<hr>
		<h2>전체 낙찰 내역 관리</h2>
		<hr>
		<br>
		<table border="1" style="width:95%;">
			<tr>
				<th width="8%">낙찰번호</th>
				<th>상품명</th>
				<th width="12%">낙찰자 ID</th>
				<th width="14%">최종 낙찰 금액</th>
				<th width="10%">결제 상태</th>
				<th width="11%">낙찰일</th>
				<th width="22%">관리</th>
			</tr>
			<c:forEach var="win" items="${ winList }">
				<tr>
					<td>${ win.no }</td>
					<td><c:out value="${ win.itemName }" /></td>
					<td><c:out value="${ win.memberId }" /></td>
					<td>${ win.price }원</td>
					<td>
						<span class="badge ${ win.paid eq 'Y' ? 'badge-active' : 'badge-wait' }">
							${ win.paidName }
						</span>
					</td>
					<td>${ win.winDate }</td>
					<td align="center">
						<%-- 결제 상태 변경 : 지금 상태의 반대 값으로 전송 --%>
						<form action="${ ctx }/admin/win/pay.do" method="post" style="display: inline;">
							<input type="hidden" name="no" value="${ win.no }">
							<input type="hidden" name="paid" value="${ win.paid eq 'Y' ? 'N' : 'Y' }">
							<button type="submit">${ win.paid eq 'Y' ? '미결제로 변경' : '결제완료 처리' }</button>
						</form>
						<%-- 낙찰 취소 --%>
						<form action="${ ctx }/admin/win/cancel.do" method="post"
							style="display: inline;" onsubmit="return confirm('낙찰을 취소하면 경매가 다시 진행중으로 돌아갑니다. 취소하시겠습니까?')">
							<input type="hidden" name="no" value="${ win.no }">
							<button type="submit" class="btn-danger">낙찰 취소</button>
						</form>
					</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty winList }">
				<tr>
					<td colspan="7" align="center">낙찰 내역이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ ctx }/admin/win/list.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ ctx }/admin/win/list.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ ctx }/admin/win/list.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
