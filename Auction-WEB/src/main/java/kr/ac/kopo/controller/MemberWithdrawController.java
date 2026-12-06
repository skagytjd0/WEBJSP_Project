package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 탈퇴
 */
public class MemberWithdrawController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if ("ADMIN".equals(loginUser.getRole())) {
			request.setAttribute("msg", "관리자는 탈퇴할 수 없습니다");
			request.setAttribute("url", "/member/mypage.do");
			return "/common/alert.jsp";
		}

		MemberService memberService = new MemberServiceImpl();
		memberService.withdraw(loginUser.getId());

		// 탈퇴 후 로그아웃 처리
		session.invalidate();

		request.setAttribute("msg", "회원 탈퇴가 완료되었습니다");
		request.setAttribute("url", "/index.jsp");
		return "/common/alert.jsp";
	}

}
