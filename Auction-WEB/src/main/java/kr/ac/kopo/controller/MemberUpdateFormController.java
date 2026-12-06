package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 정보 수정폼
 */
public class MemberUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(loginUser.getId());

		request.setAttribute("member", member);

		return "/member/updateForm.jsp";
	}

}
