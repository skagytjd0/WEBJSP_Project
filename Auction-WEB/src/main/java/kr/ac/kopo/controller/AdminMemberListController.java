package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 전체 회원 목록 조회 (관리자, 페이징 처리)
 */
public class AdminMemberListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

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

		MemberService memberService = new MemberServiceImpl();
		int totalCount = memberService.getMemberCount();
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<MemberVO> memberList = memberService.getMemberPage(startRow, endRow);

		request.setAttribute("memberList", memberList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/admin/member/list.jsp";
	}

}
