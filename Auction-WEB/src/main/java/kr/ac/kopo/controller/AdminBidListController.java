package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.bid.service.BidService;
import kr.ac.kopo.bid.service.BidServiceImpl;
import kr.ac.kopo.bid.vo.BidVO;
import kr.ac.kopo.item.service.ItemService;
import kr.ac.kopo.item.service.ItemServiceImpl;
import kr.ac.kopo.item.vo.ItemVO;

/**
 * 상품별 입찰 현황 (관리자) : 입찰 금액 내림차순, 페이징 처리
 */
public class AdminBidListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int itemNo = Integer.parseInt(request.getParameter("itemNo"));

		ItemService itemService = new ItemServiceImpl();
		ItemVO item = itemService.getItem(itemNo);

		if (item == null) {
			request.setAttribute("msg", "존재하지 않는 경매품입니다");
			request.setAttribute("url", "/admin/item/list.do");
			return "/common/alert.jsp";
		}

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
		int totalCount = bidService.getBidCountByItem(itemNo);
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<BidVO> bidList = bidService.getBidPageByItem(itemNo, startRow, endRow);

		request.setAttribute("item", item);
		request.setAttribute("bidList", bidList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/admin/bid/list.jsp";
	}

}
