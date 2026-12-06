package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;

/**
 * 답변 등록, 답변 수정 (관리자)
 * 답변은 t_inquiry의 answer 컬럼 하나라서 등록과 수정이 같은 UPDATE문
 */
public class AdminInquiryAnswerController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));
		String answer = request.getParameter("answer");

		if (answer == null || answer.isBlank()) {
			request.setAttribute("msg", "답변 내용을 입력해야 합니다");
			request.setAttribute("url", "/inquiry/detail.do?no=" + no);
			return "/common/alert.jsp";
		}

		InquiryService inquiryService = new InquiryServiceImpl();
		inquiryService.answer(no, answer);

		request.setAttribute("msg", "답변을 저장하였습니다");
		request.setAttribute("url", "/inquiry/detail.do?no=" + no);
		return "/common/alert.jsp";
	}

}
