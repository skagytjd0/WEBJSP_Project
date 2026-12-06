package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 수정폼 (회원)
 */
public class InquiryUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		int no = Integer.parseInt(request.getParameter("no"));

		InquiryService inquiryService = new InquiryServiceImpl();
		InquiryVO inquiry = inquiryService.getInquiry(no);

		// 본인 글이면서 답변대기 상태일 때만 수정 가능
		if (inquiry == null || !inquiry.getMemberId().equals(loginUser.getId())
				|| !"WAIT".equals(inquiry.getStatus())) {
			request.setAttribute("msg", "답변대기 상태인 본인 문의만 수정할 수 있습니다");
			request.setAttribute("url", "/inquiry/list.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("inquiry", inquiry);

		return "/inquiry/updateForm.jsp";
	}

}
