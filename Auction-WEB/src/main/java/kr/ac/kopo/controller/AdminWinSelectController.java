package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.win.service.WinService;
import kr.ac.kopo.win.service.WinServiceImpl;

/**
 * 낙찰자 선정 (관리자) : 경매 마감 처리
 */
public class AdminWinSelectController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int itemNo = Integer.parseInt(request.getParameter("itemNo"));

		WinService winService = new WinServiceImpl();
		String winnerId = winService.selectWinner(itemNo);

		if (winnerId == null) {
			request.setAttribute("msg", "진행중인 경매가 아니거나 입찰이 없어 낙찰자를 선정할 수 없습니다");
			request.setAttribute("url", "/admin/item/list.do");
			return "/common/alert.jsp";
		}

		request.setAttribute("msg", "경매를 마감하고 최고가 입찰자를 낙찰자로 선정하였습니다");
		request.setAttribute("url", "/admin/win/list.do");
		return "/common/alert.jsp";
	}

}
