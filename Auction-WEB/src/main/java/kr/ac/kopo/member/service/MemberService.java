package kr.ac.kopo.member.service;

import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberService {

	/** 회원가입. 아이디가 이미 있으면 false */
	boolean join(MemberVO member);

	/** 로그인. 아이디가 없거나 비밀번호가 틀리면 null */
	MemberVO login(String id, String password);

	MemberVO getMember(String id);
	List<MemberVO> getMemberList();
	int getMemberCount();
	List<MemberVO> getMemberPage(int startRow, int endRow);
	void modifyMember(MemberVO member);
	void modifyMemberByAdmin(MemberVO member);
	void withdraw(String id);
	void ban(String id);
}
