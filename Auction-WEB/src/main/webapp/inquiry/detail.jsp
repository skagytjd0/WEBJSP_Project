<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>문의 상세</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
	<div align="center">
		<hr>
		<h2>문의 상세</h2>
		<hr>
		<br>
		<table border="1" style="width:80%;">
			<tr>
				<th width="25%">번호</th>
				<td>${ inquiry.no }</td>
			</tr>
			<tr>
				<th>작성자</th>
				<td><c:out value="${ inquiry.memberId }" /></td>
			</tr>
			<tr>
				<th>제목</th>
				<td><c:out value="${ inquiry.title }" /></td>
			</tr>
			<tr>
				<th>내용</th>
				<td style="white-space: pre-wrap;"><c:out value="${ inquiry.content }" /></td>
			</tr>
			<tr>
				<th>등록일</th>
				<td>${ inquiry.regDate }</td>
			</tr>
			<tr>
				<th>상태</th>
				<td>
					<span class="badge ${ inquiry.status eq 'DONE' ? 'badge-active' : 'badge-wait' }">
						${ inquiry.statusName }
					</span>
				</td>
			</tr>
			<%-- 답변이 달린 경우에만 출력 --%>
			<c:if test="${ inquiry.status eq 'DONE' }">
				<tr>
					<th>답변 (${ inquiry.answerDate })</th>
					<td style="white-space: pre-wrap;"><c:out value="${ inquiry.answer }" /></td>
				</tr>
			</c:if>
		</table>
		<br>

		<%-- 회원 : 답변대기 상태일 때만 수정/삭제 가능 --%>
		<c:if test="${ loginUser.role eq 'USER' and inquiry.status eq 'WAIT' }">
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/inquiry/updateForm.do?no=${ inquiry.no }'">문의 수정</button>
			<form action="${ pageContext.request.contextPath }/inquiry/delete.do" method="post"
				style="display: inline;" onsubmit="return confirm('이 문의를 삭제하시겠습니까? 삭제 후 복구할 수 없습니다.')">
				<input type="hidden" name="no" value="${ inquiry.no }">
				<button type="submit" class="btn-danger">문의 삭제</button>
			</form>
		</c:if>

		<%-- 관리자 : 답변 등록 / 이미 답변이 있으면 내용이 채워져서 수정 / 문의 삭제 --%>
		<c:if test="${ loginUser.role eq 'ADMIN' }">
			<form action="${ pageContext.request.contextPath }/inquiry/delete.do" method="post"
				style="display: inline;" onsubmit="return confirm('이 문의를 삭제하시겠습니까? 삭제 후 복구할 수 없습니다.')">
				<input type="hidden" name="no" value="${ inquiry.no }">
				<button type="submit" class="btn-danger">문의 삭제</button>
			</form>
			<h3>${ inquiry.status eq 'DONE' ? '답변 수정' : '답변 등록' }</h3>
			<form action="${ pageContext.request.contextPath }/admin/inquiry/answer.do" method="post">
				<input type="hidden" name="no" value="${ inquiry.no }">
				<textarea rows="6" cols="80" name="answer" maxlength="1300" placeholder="답변 내용을 입력해 주세요" required><c:out value="${ inquiry.answer }" /></textarea>
				<br><br>
				<button type="submit">답변 저장</button>
			</form>
		</c:if>
		<br><br>
		<button type="button" onclick="location.href='${ pageContext.request.contextPath }/inquiry/list.do'">목록으로</button>
	</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
