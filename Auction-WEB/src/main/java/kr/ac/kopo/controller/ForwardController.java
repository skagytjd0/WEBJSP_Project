package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 하는 일 없이 입력폼 JSP만 보여주는 컨트롤러
 * (BoardWriteFormController 같은 클래스를 폼마다 만들지 않으려고 하나로 합침)
 */
public class ForwardController implements Controller {

	private String page;

	public ForwardController(String page) {
		this.page = page;
	}

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		return page;
	}
}
