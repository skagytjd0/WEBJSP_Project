package kr.ac.kopo.win.vo;

public class WinVO {

	private int no;
	private int itemNo;
	private String itemName;	// 경매품 테이블과 JOIN해서 가져오는 상품명
	private String memberId;
	private int price;
	private String paid;		// N(미결제), Y(결제완료)
	private String winDate;

	public WinVO() {
	}

	public String getPaidName() {
		return "Y".equals(paid) ? "결제완료" : "미결제";
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getItemNo() {
		return itemNo;
	}

	public void setItemNo(int itemNo) {
		this.itemNo = itemNo;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getPaid() {
		return paid;
	}

	public void setPaid(String paid) {
		this.paid = paid;
	}

	public String getWinDate() {
		return winDate;
	}

	public void setWinDate(String winDate) {
		this.winDate = winDate;
	}

	@Override
	public String toString() {
		return "WinVO [no=" + no + ", itemNo=" + itemNo + ", memberId=" + memberId + ", price=" + price + ", paid=" + paid + "]";
	}
}
