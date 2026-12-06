package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 상세 조회 (회원은 본인 문의만, 관리자는 답변 입력폼 포함)
 */
public class InquiryDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		int no = Integer.parseInt(request.getParameter("no"));

		InquiryService inquiryService = new InquiryServiceImpl();
		InquiryVO inquiry = inquiryService.getInquiry(no);

		boolean isAdmin = "ADMIN".equals(loginUser.getRole());

		// 없는 글이거나, 관리자가 아닌데 다른 사람 글이면 볼 수 없음
		if (inquiry == null || (!isAdmin && !inquiry.getMemberId().equals(loginUser.getId()))) {
			request.setAttribute("msg", "조회할 수 없는 문의입니다");
			request.setAttribute("url", "/inquiry/list.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("inquiry", inquiry);

		return "/inquiry/detail.jsp";
	}

}
