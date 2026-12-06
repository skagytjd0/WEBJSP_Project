package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.item.service.ItemService;
import kr.ac.kopo.item.service.ItemServiceImpl;
import kr.ac.kopo.item.vo.ItemVO;

/**
 * 경매품 등록 (관리자)
 */
public class AdminItemWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String name = request.getParameter("name");
		String description = request.getParameter("description");
		int startPrice;
		try {
			startPrice = Integer.parseInt(request.getParameter("startPrice"));
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "시작 가격은 1원 이상의 올바른 숫자로 입력해 주세요");
			request.setAttribute("url", "/admin/item/writeForm.do");
			return "/common/alert.jsp";
		}

		if (name == null || name.isBlank() || startPrice <= 0) {
			request.setAttribute("msg", "상품명과 시작 가격(1원 이상)을 입력해야 합니다");
			request.setAttribute("url", "/admin/item/writeForm.do");
			return "/common/alert.jsp";
		}

		ItemVO item = new ItemVO();
		item.setName(name);
		item.setDescription(description);
		item.setStartPrice(startPrice);

		ItemService itemService = new ItemServiceImpl();
		itemService.addItem(item);

		request.setAttribute("msg", "경매품을 등록하였습니다");
		request.setAttribute("url", "/admin/item/list.do");
		return "/common/alert.jsp";
	}

}
