package kr.ac.kopo.item.vo;

public class ItemVO {

	private int no;
	private String name;
	private String description;
	private int startPrice;
	private String status;		// ONGOING, CLOSED, CANCELED
	private String regDate;
	private int currentPrice;	// 현재 최고 입찰가 (입찰이 없으면 0)
	private int bidCount;		// 입찰 건수

	public ItemVO() {
	}

	public String getStatusName() {
		if ("CLOSED".equals(status)) return "마감";
		if ("CANCELED".equals(status)) return "취소";
		return "진행중";
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getStartPrice() {
		return startPrice;
	}

	public void setStartPrice(int startPrice) {
		this.startPrice = startPrice;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public int getCurrentPrice() {
		return currentPrice;
	}

	public void setCurrentPrice(int currentPrice) {
		this.currentPrice = currentPrice;
	}

	public int getBidCount() {
		return bidCount;
	}

	public void setBidCount(int bidCount) {
		this.bidCount = bidCount;
	}

	@Override
	public String toString() {
		return "ItemVO [no=" + no + ", name=" + name + ", startPrice=" + startPrice + ", status=" + status + "]";
	}
}
