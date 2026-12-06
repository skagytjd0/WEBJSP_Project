package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.inquiry.service.InquiryService;
import kr.ac.kopo.inquiry.service.InquiryServiceImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 문의 목록 (회원 : 본인 문의만, 관리자 : 전체 문의, 페이징 처리)
 */
public class InquiryListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		int page = 1;
		String pageParam = request.getParameter("page");
		if (pageParam != null && !pageParam.isBlank()) {
			try {
				page = Integer.parseInt(pageParam);
				if (page < 1) page = 1;
			} catch (NumberFormatException e) {
				page = 1;
			}
		}

		int pageSize = 5;
		int blockSize = 5;

		InquiryService inquiryService = new InquiryServiceImpl();
		int totalCount;
		if ("ADMIN".equals(loginUser.getRole())) {
			totalCount = inquiryService.getInquiryCount();
		} else {
			totalCount = inquiryService.getMyInquiryCount(loginUser.getId());
		}

		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<InquiryVO> inquiryList;
		if ("ADMIN".equals(loginUser.getRole())) {
			inquiryList = inquiryService.getInquiryPage(startRow, endRow);
		} else {
			inquiryList = inquiryService.getMyInquiryPage(loginUser.getId(), startRow, endRow);
		}

		request.setAttribute("inquiryList", inquiryList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/inquiry/list.jsp";
	}

}
