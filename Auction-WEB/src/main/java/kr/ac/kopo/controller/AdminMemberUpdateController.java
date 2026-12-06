package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 상태 및 정보 관리 (관리자)
 */
public class AdminMemberUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String name = request.getParameter("name");
		String status = request.getParameter("status");

		// 이름은 필수, 상태는 정해진 값만 허용
		boolean validStatus = "ACTIVE".equals(status) || "BANNED".equals(status) || "LEFT".equals(status);

		if (name == null || name.isBlank() || !validStatus) {
			request.setAttribute("msg", "입력값이 올바르지 않습니다");
			request.setAttribute("url", "/admin/member/list.do");
			return "/common/alert.jsp";
		}

		MemberVO member = new MemberVO();
		member.setId(request.getParameter("id"));
		member.setName(name);
		member.setMobile(request.getParameter("mobile"));
		member.setEmail(request.getParameter("email"));
		member.setAddress(request.getParameter("address"));
		member.setStatus(status);

		MemberService memberService = new MemberServiceImpl();
		memberService.modifyMemberByAdmin(member);

		request.setAttribute("msg", "회원 정보를 수정하였습니다");
		request.setAttribute("url", "/admin/member/list.do");
		return "/common/alert.jsp";
	}

}
