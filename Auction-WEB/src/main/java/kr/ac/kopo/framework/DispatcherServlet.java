package kr.ac.kopo.framework;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.member.vo.MemberVO;

@WebServlet("*.do")
public class DispatcherServlet extends HttpServlet {

	private HandlerMapping mappings;

	/**
	 * 로그인하지 않아도 들어올 수 있는 URI (나머지는 전부 로그인 필요)
	 */
	private List<String> publicUris = Arrays.asList(
			"/item/list.do", "/item/detail.do",
			"/member/joinForm.do", "/member/join.do",
			"/member/loginForm.do", "/member/login.do", "/member/logout.do");

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		mappings = new HandlerMapping();
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// POST로 넘어온 한글 깨짐 방지
		request.setCharacterEncoding("UTF-8");

		String context = request.getContextPath();

		String uri = request.getRequestURI();
		uri = uri.substring(context.length());

		System.out.println("요청 URI : " + uri);

		try {

			Controller control = mappings.getController(uri);

			// 등록되지 않은 URI : 오류 화면 대신 안내 후 메인으로 복구
			if (control == null) {
				request.setAttribute("msg", "존재하지 않는 페이지입니다");
				request.setAttribute("url", "/index.jsp");
				RequestDispatcher dispacher = request.getRequestDispatcher("/common/alert.jsp");
				dispacher.forward(request, response);
				return;
			}

			String callPage = null;

			// 권한 검사 : 세션에 저장된 로그인 회원 확인
			HttpSession session = request.getSession();
			MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

			if (uri.startsWith("/admin/")) {
				// 관리자 전용 URI
				if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
					request.setAttribute("msg", "관리자만 이용할 수 있습니다");
					request.setAttribute("url", "/index.jsp");
					callPage = "/common/alert.jsp";
				}
			} else if (!publicUris.contains(uri) && loginUser == null) {
				// 로그인이 필요한 URI
				request.setAttribute("msg", "로그인 후 이용할 수 있습니다");
				request.setAttribute("url", "/member/loginForm.do");
				callPage = "/common/alert.jsp";
			}

			// 권한 검사를 통과한 경우에만 컨트롤러 실행
			if (callPage == null) {
				callPage = control.handleRequest(request, response);
			}

			if (callPage.startsWith("redirect:")) {
				// "redirect:/item/list.do" 형태면 해당 주소로 다시 요청하게 함
				response.sendRedirect(context + callPage.substring("redirect:".length()));
			} else {
				RequestDispatcher dispacher = request.getRequestDispatcher(callPage);
				dispacher.forward(request, response);
			}

		} catch (NumberFormatException e) {
			e.printStackTrace();
			request.setAttribute("msg", "잘못된 숫자 형식의 요청입니다");
			request.setAttribute("url", "/index.jsp");
			RequestDispatcher dispacher = request.getRequestDispatcher("/common/alert.jsp");
			dispacher.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("msg", "요청 처리 중 오류가 발생하였습니다. 다시 시도해 주세요");
			request.setAttribute("url", "/index.jsp");
			RequestDispatcher dispacher = request.getRequestDispatcher("/common/alert.jsp");
			dispacher.forward(request, response);
		}

	}

}
