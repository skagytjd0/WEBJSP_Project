package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Controller {

	/**
	 * @return 응답할 jsp 파일명. "redirect:/xxx.do" 형태면 해당 URI로 이동
	 */
	String handleRequest(HttpServletRequest request, HttpServletResponse response)
				throws Exception;
}
