package kr.ac.kopo.member.vo;

public class MemberVO {

	private String id;
	private String password;
	private String name;
	private String mobile;
	private String email;
	private String address;
	private String role;		// USER, ADMIN
	private String status;		// ACTIVE, BANNED, LEFT
	private String regDate;

	public MemberVO() {
	}

	/**
	 * 화면 출력용 상태명  ( JSP에서 ${ member.statusName } )
	 */
	public String getStatusName() {
		if ("BANNED".equals(status)) return "추방";
		if ("LEFT".equals(status)) return "탈퇴";
		return "정상";
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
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

	@Override
	public String toString() {
		return "MemberVO [id=" + id + ", name=" + name + ", role=" + role + ", status=" + status + "]";
	}
}
