package kr.ac.kopo.inquiry.vo;

public class InquiryVO {

	private int no;
	private String memberId;
	private String title;
	private String content;
	private String answer;
	private String status;		// WAIT(답변대기), DONE(답변완료)
	private String regDate;
	private String answerDate;

	public InquiryVO() {
	}

	public String getStatusName() {
		return "DONE".equals(status) ? "답변완료" : "답변대기";
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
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

	public String getAnswerDate() {
		return answerDate;
	}

	public void setAnswerDate(String answerDate) {
		this.answerDate = answerDate;
	}

	@Override
	public String toString() {
		return "InquiryVO [no=" + no + ", memberId=" + memberId + ", title=" + title + ", status=" + status + "]";
	}
}
