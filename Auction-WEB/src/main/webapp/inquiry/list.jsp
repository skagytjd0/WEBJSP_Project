<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>고객문의</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<%-- 회원 : 본인 문의만 / 관리자 : 전체 문의 (컨트롤러에서 구분해서 조회) --%>
		<hr>
		<h2>${ loginUser.role eq 'ADMIN' ? '전체 문의 목록' : '내 문의 목록' }</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="7%">번호</th>
				<th>제목</th>
				<th width="15%">작성자</th>
				<th width="12%">상태</th>
				<th width="15%">등록일</th>
			</tr>
			<c:forEach var="inquiry" items="${ inquiryList }">
				<tr>
					<td>${ inquiry.no }</td>
					<td>
						<a href="${ pageContext.request.contextPath }/inquiry/detail.do?no=${ inquiry.no }">
							<c:out value="${ inquiry.title }" />
						</a>
					</td>
					<td><c:out value="${ inquiry.memberId }" /></td>
					<td>
						<span class="badge ${ inquiry.status eq 'DONE' ? 'badge-active' : 'badge-wait' }">
							${ inquiry.statusName }
						</span>
					</td>
					<td>${ inquiry.regDate }</td>
				</tr>
			</c:forEach>
			<c:if test="${ empty inquiryList }">
				<tr>
					<td colspan="5" align="center">등록된 문의가 없습니다</td>
				</tr>
			</c:if>
		</table>
		<br>
		<div class="paging">
			<c:if test="${ startPage gt 1 }">
				<a href="${ pageContext.request.contextPath }/inquiry/list.do?page=${ startPage - 1 }">[이전]</a>
			</c:if>
			<c:forEach var="p" begin="${ startPage }" end="${ endPage }">
				<c:choose>
					<c:when test="${ p eq page }">
						<strong>[${ p }]</strong>
					</c:when>
					<c:otherwise>
						<a href="${ pageContext.request.contextPath }/inquiry/list.do?page=${ p }">${ p }</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${ endPage lt totalPage }">
				<a href="${ pageContext.request.contextPath }/inquiry/list.do?page=${ endPage + 1 }">[다음]</a>
			</c:if>
		</div>
		<br>
		<c:if test="${ loginUser.role eq 'USER' }">
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/inquiry/writeForm.do'">문의 등록</button>
		</c:if>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
