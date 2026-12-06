package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.bid.service.BidService;
import kr.ac.kopo.bid.service.BidServiceImpl;
import kr.ac.kopo.bid.vo.BidVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 경매 입찰 (회원)
 */
public class BidWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		MemberVO loginUser = (MemberVO) request.getSession().getAttribute("loginUser");

		int itemNo;
		try {
			itemNo = Integer.parseInt(request.getParameter("itemNo"));
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "잘못된 경매품 번호입니다");
			request.setAttribute("url", "/item/list.do");
			return "/common/alert.jsp";
		}

		int price;
		try {
			price = Integer.parseInt(request.getParameter("price"));
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "입찰 금액은 올바른 숫자로 입력해 주세요");
			request.setAttribute("url", "/item/detail.do?no=" + itemNo);
			return "/common/alert.jsp";
		}

		String msg = null;

		if (!"USER".equals(loginUser.getRole())) {
			msg = "회원만 입찰할 수 있습니다";
		} else {
			BidVO bid = new BidVO();
			bid.setItemNo(itemNo);
			bid.setMemberId(loginUser.getId());
			bid.setPrice(price);

			// 성공하면 null, 실패하면 실패 이유가 반환됨
			BidService bidService = new BidServiceImpl();
			msg = bidService.bid(bid);
		}

		if (msg == null) {
			msg = "입찰을 완료하였습니다";
		}

		request.setAttribute("msg", msg);
		request.setAttribute("url", "/item/detail.do?no=" + itemNo);
		return "/common/alert.jsp";
	}

}
