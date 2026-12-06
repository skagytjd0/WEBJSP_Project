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
 * 경매품 상세 조회 (입찰 화면 + 입찰 현황)
 */
public class ItemDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));

		ItemService itemService = new ItemServiceImpl();
		ItemVO item = itemService.getItem(no);

		if (item == null) {
			request.setAttribute("msg", "존재하지 않는 경매품입니다");
			request.setAttribute("url", "/item/list.do");
			return "/common/alert.jsp";
		}

		BidService bidService = new BidServiceImpl();
		List<BidVO> bidList = bidService.getBidListByItem(no);

		request.setAttribute("item", item);
		request.setAttribute("bidList", bidList);

		return "/item/detail.jsp";
	}

}
