package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 정보 수정
 */
public class MemberUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		String password = request.getParameter("password");
		String name = request.getParameter("name");

		if (password == null || password.isBlank() || name == null || name.isBlank()) {
			request.setAttribute("msg", "비밀번호와 이름은 반드시 입력해야 합니다");
			request.setAttribute("url", "/member/updateForm.do");
			return "/common/alert.jsp";
		}

		MemberVO member = new MemberVO();
		// 아이디는 파라미터가 아니라 세션에서 가져옴 (다른 사람 정보를 수정하지 못하게)
		member.setId(loginUser.getId());
		member.setPassword(password);
		member.setName(name);
		member.setMobile(request.getParameter("mobile"));
		member.setEmail(request.getParameter("email"));
		member.setAddress(request.getParameter("address"));

		MemberService memberService = new MemberServiceImpl();
		memberService.modifyMember(member);

		// 세션의 로그인 정보도 수정된 내용으로 교체
		session.setAttribute("loginUser", memberService.getMember(loginUser.getId()));

		request.setAttribute("msg", "회원 정보를 수정하였습니다");
		request.setAttribute("url", "/member/mypage.do");
		return "/common/alert.jsp";
	}

}
