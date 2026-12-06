package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.bid.service.BidService;
import kr.ac.kopo.bid.service.BidServiceImpl;
import kr.ac.kopo.bid.vo.BidVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 입찰 내역 조회 (회원, 페이징 처리)
 */
public class BidMyListController implements Controller {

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

		BidService bidService = new BidServiceImpl();
		int totalCount = bidService.getMyBidCount(loginUser.getId());
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<BidVO> bidList = bidService.getMyBidPage(loginUser.getId(), startRow, endRow);

		request.setAttribute("bidList", bidList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/bid/myList.jsp";
	}

}
