<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>경매품 상세</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>경매품 상세</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="25%">번호</th>
				<td>${ item.no }</td>
			</tr>
			<tr>
				<th>상품명</th>
				<td><c:out value="${ item.name }" /></td>
			</tr>
			<tr>
				<th>설명</th>
				<td style="white-space: pre-wrap;"><c:out value="${ item.description }" /></td>
			</tr>
			<tr>
				<th>시작 가격</th>
				<td>${ item.startPrice }원</td>
			</tr>
			<tr>
				<th>현재 최고가</th>
				<td>
					<c:choose>
						<c:when test="${ item.bidCount eq 0 }">입찰 없음</c:when>
						<c:otherwise>${ item.currentPrice }원 (입찰 ${ item.bidCount }건)</c:otherwise>
					</c:choose>
				</td>
			</tr>
			<tr>
				<th>상태</th>
				<td>
					<span class="badge ${ item.status eq 'ONGOING' ? 'badge-active' : (item.status eq 'CLOSED' ? 'badge-closed' : 'badge-danger') }">
						${ item.statusName }
					</span>
				</td>
			</tr>
		</table>
		<br>

		<%-- 경매 입찰 : 진행중인 경매 + 로그인한 회원에게만 입찰폼 출력 --%>
		<c:choose>
			<c:when test="${ item.status ne 'ONGOING' }">
				<p>입찰할 수 없는 경매입니다.</p>
			</c:when>
			<c:when test="${ empty loginUser }">
				<p><a href="${ pageContext.request.contextPath }/member/loginForm.do">로그인</a> 후 입찰할 수 있습니다.</p>
			</c:when>
			<c:when test="${ loginUser.role eq 'USER' }">
				<c:set var="minBidPrice" value="${ item.bidCount eq 0 ? item.startPrice : item.currentPrice + 1 }" />
				<div class="info-box" style="text-align: center;">
					<form action="${ pageContext.request.contextPath }/bid/write.do" method="post"
						onsubmit="return confirm('입력한 금액으로 입찰하시겠습니까?')">
						<input type="hidden" name="itemNo" value="${ item.no }">
						<strong>입찰 금액 :</strong>
						<input type="number" name="price" required
							min="${ minBidPrice }" max="2000000000" placeholder="${ minBidPrice } 이상 입력"> 원
						<button type="submit">입찰하기</button>
					</form>
					<div class="help-text">
						최소 입찰 가능 금액은 <strong>${ minBidPrice }원</strong> 이상입니다. (입찰 후 취소는 관리자 문의 필요)
					</div>
				</div>
			</c:when>
		</c:choose>
		<br>
		<h3>입찰 현황</h3>
		<table border="1" style="width:80%;">
			<tr>
				<th width="15%">입찰번호</th>
				<th>입찰자</th>
				<th width="25%">입찰 금액</th>
				<th width="25%">입찰일시</th>
			</tr>
			<c:forEach var="bid" items="${ bidList }">
				<tr>
					<td>${ bid.no }</td>
					<td><c:out value="${ bid.memberId }" /></td>
					<td>${ bid.price }원</td>
					<td>${ bid.bidDate }</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty bidList }">
				<tr>
					<td colspan="4" align="center">아직 입찰 내역이 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<button type="button" onclick="location.href='${ pageContext.request.contextPath }/item/list.do'">목록으로</button>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
