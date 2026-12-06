package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 로그인
 */
public class LoginController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String id = request.getParameter("id");
		String password = request.getParameter("password");

		if (id == null || id.isBlank() || password == null || password.isBlank()) {
			request.setAttribute("msg", "아이디와 비밀번호를 모두 입력해 주세요");
			request.setAttribute("url", "/member/loginForm.do");
			return "/common/alert.jsp";
		}

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.login(id, password);

		String msg = null;
		if (member == null) {
			msg = "아이디 또는 비밀번호가 올바르지 않습니다";
		} else if ("BANNED".equals(member.getStatus())) {
			msg = "추방된 회원은 로그인할 수 없습니다";
		} else if ("LEFT".equals(member.getStatus())) {
			msg = "탈퇴한 회원입니다";
		}

		if (msg != null) {
			request.setAttribute("msg", msg);
			request.setAttribute("url", "/member/loginForm.do");
			return "/common/alert.jsp";
		}

		// 로그인 성공 : 세션 공유영역에 로그인 회원 등록
		// (브라우저를 닫거나 로그아웃할 때까지 모든 JSP에서 ${ loginUser }로 사용 가능)
		HttpSession session = request.getSession();
		session.setAttribute("loginUser", member);

		return "redirect:/index.jsp";
	}

}
