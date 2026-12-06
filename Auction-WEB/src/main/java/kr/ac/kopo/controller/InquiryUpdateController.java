package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 수정 (회원)
 */
public class InquiryUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		int no = Integer.parseInt(request.getParameter("no"));
		String title = request.getParameter("title");
		String content = request.getParameter("content");

		if (title == null || title.isBlank() || content == null || content.isBlank()) {
			request.setAttribute("msg", "제목과 내용을 입력해야 합니다");
			request.setAttribute("url", "/inquiry/updateForm.do?no=" + no);
			return "/common/alert.jsp";
		}

		InquiryVO inquiry = new InquiryVO();
		inquiry.setNo(no);
		inquiry.setMemberId(loginUser.getId());
		inquiry.setTitle(title);
		inquiry.setContent(content);

		// 본인 글 + 답변대기 조건은 SQL의 where절에서 한 번 더 검사
		InquiryService inquiryService = new InquiryServiceImpl();
		boolean success = inquiryService.modifyInquiry(inquiry);

		if (!success) {
			request.setAttribute("msg", "답변대기 상태인 본인 문의만 수정할 수 있습니다");
			request.setAttribute("url", "/inquiry/list.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("msg", "문의를 수정하였습니다");
		request.setAttribute("url", "/inquiry/detail.do?no=" + no);
		return "/common/alert.jsp";
	}

}
