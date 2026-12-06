package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.win.service.WinService;
import kr.ac.kopo.win.service.WinServiceImpl;

/**
 * 낙찰 건의 결제 상태 변경 (관리자)
 */
public class AdminWinPayController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));
		String paid = request.getParameter("paid");		// Y 또는 N

		WinService winService = new WinServiceImpl();
		winService.changePaid(no, paid);

		return "redirect:/admin/win/list.do";
	}

}
