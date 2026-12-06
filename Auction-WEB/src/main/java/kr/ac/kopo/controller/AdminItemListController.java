package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.item.service.ItemService;
import kr.ac.kopo.item.service.ItemServiceImpl;
import kr.ac.kopo.item.vo.ItemVO;

/**
 * 경매품 목록/관리 (관리자) : 마감, 취소된 경매까지 전부 페이징 조회
 */
public class AdminItemListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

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

		ItemService itemService = new ItemServiceImpl();
		int totalCount = itemService.getAllCount();
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<ItemVO> itemList = itemService.getAllPage(startRow, endRow);

		request.setAttribute("itemList", itemList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/admin/item/list.jsp";
	}

}
