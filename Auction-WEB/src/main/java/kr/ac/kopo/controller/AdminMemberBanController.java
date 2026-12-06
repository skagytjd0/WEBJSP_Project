package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;

/**
 * 악성 회원 추방 (관리자)
 */
public class AdminMemberBanController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String id = request.getParameter("id");

		MemberService memberService = new MemberServiceImpl();
		memberService.ban(id);

		request.setAttribute("msg", "해당 회원을 추방하였습니다");
		request.setAttribute("url", "/admin/member/list.do");
		return "/common/alert.jsp";
	}

}
