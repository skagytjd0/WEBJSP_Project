package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.bid.service.BidService;
import kr.ac.kopo.bid.service.BidServiceImpl;

/**
 * 입찰 취소 (관리자) : 입찰 한 건 삭제
 */
public class AdminBidDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));
		int itemNo = Integer.parseInt(request.getParameter("itemNo"));

		BidService bidService = new BidServiceImpl();
		bidService.cancelBid(no);

		request.setAttribute("msg", "입찰을 취소(삭제)하였습니다");
		request.setAttribute("url", "/admin/bid/list.do?itemNo=" + itemNo);
		return "/common/alert.jsp";
	}

}
