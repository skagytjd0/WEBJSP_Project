package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 삭제 (회원 : 본인 답변대기 글만 삭제, 관리자 : 전체 삭제 가능)
 */
public class InquiryDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");
		int no = Integer.parseInt(request.getParameter("no"));

		InquiryService inquiryService = new InquiryServiceImpl();
		boolean success;

		if ("ADMIN".equals(loginUser.getRole())) {
			success = inquiryService.removeInquiryByAdmin(no);
		} else {
			success = inquiryService.removeInquiry(no, loginUser.getId());
		}

		if (success) {
			request.setAttribute("msg", "문의를 삭제하였습니다");
		} else {
			request.setAttribute("msg", "답변이 완료되었거나 삭제할 수 없는 문의입니다");
		}

		request.setAttribute("url", "/inquiry/list.do");
		return "/common/alert.jsp";
	}

}

