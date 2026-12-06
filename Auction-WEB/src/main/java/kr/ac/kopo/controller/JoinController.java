package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원가입
 */
public class JoinController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String id = request.getParameter("id");
		String password = request.getParameter("password");
		String name = request.getParameter("name");

		// 필수 입력값 검사
		if (id == null || id.isBlank() || password == null || password.isBlank()
				|| name == null || name.isBlank()) {
			request.setAttribute("msg", "아이디, 비밀번호, 이름은 반드시 입력해야 합니다");
			request.setAttribute("url", "/member/joinForm.do");
			return "/common/alert.jsp";
		}

		MemberVO member = new MemberVO();
		member.setId(id.trim());
		member.setPassword(password);
		member.setName(name);
		member.setMobile(request.getParameter("mobile"));
		member.setEmail(request.getParameter("email"));
		member.setAddress(request.getParameter("address"));

		MemberService memberService = new MemberServiceImpl();
		boolean success = memberService.join(member);

		if (!success) {
			request.setAttribute("msg", "이미 사용중인 아이디입니다");
			request.setAttribute("url", "/member/joinForm.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("msg", "회원가입을 완료하였습니다. 로그인해 주세요");
		request.setAttribute("url", "/member/loginForm.do");
		return "/common/alert.jsp";
	}

}
