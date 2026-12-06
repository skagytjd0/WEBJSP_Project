package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.item.service.ItemService;
import kr.ac.kopo.item.service.ItemServiceImpl;

/**
 * 경매 취소 (관리자)
 */
public class AdminItemCancelController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		int no = Integer.parseInt(request.getParameter("no"));

		ItemService itemService = new ItemServiceImpl();
		boolean success = itemService.cancelItem(no);

		request.setAttribute("msg", success ? "경매를 취소하였습니다" : "진행중인 경매만 취소할 수 있습니다");
		request.setAttribute("url", "/admin/item/list.do");
		return "/common/alert.jsp";
	}

}
