package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 정보 조회
 */
public class MyPageController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		// 세션에 있는 정보 대신 DB에서 최신 정보를 다시 조회
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(loginUser.getId());

		request.setAttribute("member", member);

		return "/member/mypage.jsp";
	}

}
