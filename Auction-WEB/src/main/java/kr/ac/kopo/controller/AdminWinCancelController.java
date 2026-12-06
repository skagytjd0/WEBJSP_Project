package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.win.service.WinService;
import kr.ac.kopo.win.service.WinServiceImpl;

/**
 * 낙찰 취소 처리 (관리자) : 낙찰을 취소하고 경매를 다시 진행중으로 되돌림
 */
public class AdminWinCancelController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));

		WinService winService = new WinServiceImpl();
		winService.cancelWin(no);

		request.setAttribute("msg", "낙찰을 취소하고 경매를 진행중 상태로 되돌렸습니다");
		request.setAttribute("url", "/admin/win/list.do");
		return "/common/alert.jsp";
	}

}
