<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%--
	컨트롤러가 request 공유영역에 등록한 msg를 알림창으로 띄운 후 url로 이동
	(Mission-WEB-MVC의 board/write.jsp를 모든 기능에서 같이 쓰도록 만든 것)
 --%>
<script>
	alert('${ msg }')
	location.href = '${ pageContext.request.contextPath }${ url }'
</script>
