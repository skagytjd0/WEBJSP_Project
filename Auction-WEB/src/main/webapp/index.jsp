<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>KOPO 경매</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>KOPO 경매 시스템</h2>
		<hr>
		<br>
		<c:set var="ctx" value="${ pageContext.request.contextPath }" />
		<c:choose>
			<c:when test="${ empty loginUser }">
				<p>로그인하면 진행 중인 경매에 바로 참여할 수 있습니다.</p>
				<div class="quick-actions">
					<a class="btn" href="${ ctx }/item/list.do">진행중인 경매 보기</a>
					<a class="btn btn-secondary" href="${ ctx }/member/loginForm.do">로그인</a>
					<a class="btn btn-secondary" href="${ ctx }/member/joinForm.do">회원가입</a>
				</div>
			</c:when>
			<c:when test="${ loginUser.role eq 'ADMIN' }">
				<p>관리자로 로그인하였습니다. 자주 사용하는 관리 메뉴로 바로 이동할 수 있습니다.</p>
				<div class="quick-actions">
					<a class="btn" href="${ ctx }/admin/item/list.do">경매품 / 입찰 관리</a>
					<a class="btn btn-secondary" href="${ ctx }/admin/win/list.do">낙찰 관리</a>
					<a class="btn btn-secondary" href="${ ctx }/admin/member/list.do">회원 관리</a>
					<a class="btn btn-secondary" href="${ ctx }/inquiry/list.do">고객문의 관리</a>
				</div>
			</c:when>
			<c:otherwise>
				<p><strong><c:out value="${ loginUser.name }" /></strong>님 환영합니다. 원하는 경매품에 입찰해 보세요.</p>
				<div class="quick-actions">
					<a class="btn" href="${ ctx }/item/list.do">진행중인 경매 보기</a>
					<a class="btn btn-secondary" href="${ ctx }/bid/myList.do">내 입찰현황</a>
					<a class="btn btn-secondary" href="${ ctx }/win/myList.do">내 낙찰 목록</a>
					<a class="btn btn-secondary" href="${ ctx }/inquiry/list.do">고객문의</a>
				</div>
			</c:otherwise>
		</c:choose>

		<div class="info-box">
			<strong>이용 안내</strong><br>
			1. 경매품 목록에서 상품을 선택하면 현재 최고가와 실시간 입찰 현황을 확인할 수 있습니다.<br>
			2. 입찰 금액은 첫 입찰 시 <strong>시작 가격 이상</strong>, 기존 입찰이 있으면 <strong>현재 최고가보다 높은 금액</strong>만 가능합니다.<br>
			3. 경매 마감 시 최고가 입찰자가 낙찰자로 선정되며, 내 낙찰 목록에서 결제 상태를 확인할 수 있습니다.
		</div>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
