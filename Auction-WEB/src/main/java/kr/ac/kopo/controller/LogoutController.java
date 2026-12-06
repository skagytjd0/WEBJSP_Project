package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 로그아웃
 */
public class LogoutController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 세션에 저장된 로그인 정보를 모두 삭제
		request.getSession().invalidate();

		return "redirect:/index.jsp";
	}

}
