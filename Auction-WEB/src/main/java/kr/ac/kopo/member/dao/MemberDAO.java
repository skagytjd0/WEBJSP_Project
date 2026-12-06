package kr.ac.kopo.member.dao;

import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberDAO {

	/** 회원 저장 (회원가입) */
	void save(MemberVO member);

	/** 아이디로 회원 한 명 조회 (없으면 null) */
	MemberVO findById(String id);

	/** 전체 회원 조회 */
	List<MemberVO> findAll();

	/** 전체 회원 수 */
	int countAll();

	/** 전체 회원 페이징 조회 */
	List<MemberVO> findAllPage(int startRow, int endRow);

	/** 회원 본인의 정보 수정 (비밀번호, 이름, 모바일, 이메일, 주소) */
	void update(MemberVO member);

	/** 관리자의 회원 정보 수정 (이름, 모바일, 이메일, 주소, 상태) */
	void updateByAdmin(MemberVO member);

	/** 회원 상태 변경 (탈퇴 : LEFT, 추방 : BANNED) */
	void updateStatus(String id, String status);
}
