package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 등록 (회원)
 */
public class InquiryWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		String title = request.getParameter("title");
		String content = request.getParameter("content");

		if (title == null || title.isBlank() || content == null || content.isBlank()) {
			request.setAttribute("msg", "제목과 내용을 입력해야 합니다");
			request.setAttribute("url", "/inquiry/writeForm.do");
			return "/common/alert.jsp";
		}

		InquiryVO inquiry = new InquiryVO();
		inquiry.setMemberId(loginUser.getId());
		inquiry.setTitle(title);
		inquiry.setContent(content);

		InquiryService inquiryService = new InquiryServiceImpl();
		inquiryService.addInquiry(inquiry);

		request.setAttribute("msg", "문의를 등록하였습니다");
		request.setAttribute("url", "/inquiry/list.do");
		return "/common/alert.jsp";
	}

}
