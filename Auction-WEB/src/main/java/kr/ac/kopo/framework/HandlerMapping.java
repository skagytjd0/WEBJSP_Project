package kr.ac.kopo.framework;

import java.util.HashMap;
import java.util.Map;

import kr.ac.kopo.controller.*;

public class HandlerMapping {

	private Map<String, Controller> mappings;

	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();

		// ===== 사용자(USER) =====
		mappings.put("/member/joinForm.do", new ForwardController("/member/joinForm.jsp"));
		mappings.put("/member/join.do", new JoinController());
		mappings.put("/member/loginForm.do", new ForwardController("/member/loginForm.jsp"));
		mappings.put("/member/login.do", new LoginController());
		mappings.put("/member/logout.do", new LogoutController());
		mappings.put("/member/mypage.do", new MyPageController());
		mappings.put("/member/updateForm.do", new MemberUpdateFormController());
		mappings.put("/member/update.do", new MemberUpdateController());
		mappings.put("/member/withdraw.do", new MemberWithdrawController());
		mappings.put("/admin/member/list.do", new AdminMemberListController());
		mappings.put("/admin/member/ban.do", new AdminMemberBanController());
		mappings.put("/admin/member/updateForm.do", new AdminMemberUpdateFormController());
		mappings.put("/admin/member/update.do", new AdminMemberUpdateController());

		// ===== 경매(ORDER) =====
		mappings.put("/bid/write.do", new BidWriteController());
		mappings.put("/item/list.do", new ItemListController());
		mappings.put("/item/detail.do", new ItemDetailController());
		mappings.put("/admin/item/list.do", new AdminItemListController());
		mappings.put("/admin/item/cancel.do", new AdminItemCancelController());
		mappings.put("/admin/item/writeForm.do", new ForwardController("/admin/item/writeForm.jsp"));
		mappings.put("/admin/item/write.do", new AdminItemWriteController());

		// ===== 고객문의(INQUIRY) =====
		mappings.put("/inquiry/writeForm.do", new ForwardController("/inquiry/writeForm.jsp"));
		mappings.put("/inquiry/write.do", new InquiryWriteController());
		mappings.put("/inquiry/list.do", new InquiryListController());
		mappings.put("/inquiry/detail.do", new InquiryDetailController());
		mappings.put("/inquiry/updateForm.do", new InquiryUpdateFormController());
		mappings.put("/inquiry/update.do", new InquiryUpdateController());
		mappings.put("/inquiry/delete.do", new InquiryDeleteController());
		mappings.put("/admin/inquiry/answer.do", new AdminInquiryAnswerController());

		// ===== 낙찰내역(WIN) =====
		mappings.put("/admin/win/select.do", new AdminWinSelectController());
		mappings.put("/win/myList.do", new WinMyListController());
		mappings.put("/admin/win/list.do", new AdminWinListController());
		mappings.put("/admin/win/pay.do", new AdminWinPayController());
		mappings.put("/admin/win/cancel.do", new AdminWinCancelController());

		// ===== 입찰내역(BID) =====
		mappings.put("/bid/myList.do", new BidMyListController());
		mappings.put("/admin/bid/list.do", new AdminBidListController());
		mappings.put("/admin/bid/delete.do", new AdminBidDeleteController());
	}

	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
