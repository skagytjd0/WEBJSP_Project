package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.win.service.WinService;
import kr.ac.kopo.win.service.WinServiceImpl;
import kr.ac.kopo.win.vo.WinVO;

/**
 * 전체 낙찰 내역 관리 (관리자, 페이징 처리)
 */
public class AdminWinListController implements Controller {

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

		WinService winService = new WinServiceImpl();
		int totalCount = winService.getWinCount();
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		if (totalPage < 1) totalPage = 1;
		if (page > totalPage) page = totalPage;

		int startRow = (page - 1) * pageSize + 1;
		int endRow = page * pageSize;

		int startPage = ((page - 1) / blockSize) * blockSize + 1;
		int endPage = startPage + blockSize - 1;
		if (endPage > totalPage) endPage = totalPage;

		List<WinVO> winList = winService.getWinPage(startRow, endRow);

		request.setAttribute("winList", winList);
		request.setAttribute("page", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("startPage", startPage);
		request.setAttribute("endPage", endPage);

		return "/admin/win/list.jsp";
	}

}
