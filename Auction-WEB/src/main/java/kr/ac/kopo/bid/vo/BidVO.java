package kr.ac.kopo.bid.vo;

public class BidVO {

	private int no;
	private int itemNo;
	private String itemName;	// 경매품 테이블과 JOIN해서 가져오는 상품명
	private String memberId;
	private int price;
	private String bidDate;

	public BidVO() {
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

	public String getBidDate() {
		return bidDate;
	}

	public void setBidDate(String bidDate) {
		this.bidDate = bidDate;
	}

	@Override
	public String toString() {
		return "BidVO [no=" + no + ", itemNo=" + itemNo + ", memberId=" + memberId + ", price=" + price + "]";
	}
}
