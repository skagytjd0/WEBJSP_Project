package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 상태 및 정보 관리 수정폼 (관리자)
 */
public class AdminMemberUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String id = request.getParameter("id");

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(id);

		if (member == null) {
			request.setAttribute("msg", "존재하지 않는 회원입니다");
			request.setAttribute("url", "/admin/member/list.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("member", member);

		return "/admin/member/updateForm.jsp";
	}

}
