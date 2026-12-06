package kr.ac.kopo.inquiry.dao;

import java.util.List;

import kr.ac.kopo.inquiry.vo.InquiryVO;

public interface InquiryDAO {

	/** 문의 저장 */
	void save(InquiryVO inquiry);

	/** 전체 문의 조회 (관리자용) */
	List<InquiryVO> findAll();

	/** 회원 본인이 작성한 문의만 조회 */
	List<InquiryVO> findByMember(String memberId);

	/** 전체 문의 건수 (관리자용) */
	int countAll();

	/** 전체 문의 페이징 조회 (관리자용) */
	List<InquiryVO> findAllPage(int startRow, int endRow);

	/** 회원 본인이 작성한 문의 건수 */
	int countByMember(String memberId);

	/** 회원 본인이 작성한 문의 페이징 조회 */
	List<InquiryVO> findByMemberPage(String memberId, int startRow, int endRow);

	/** 문의 번호로 한 건 조회 (없으면 null) */
	InquiryVO findByNo(int no);

	/**
	 * 문의 수정 : 본인 글이면서 답변대기 상태일 때만 수정됨
	 * @return 수정된 행의 개수 (0이면 수정 안 됨)
	 */
	int update(InquiryVO inquiry);

	/**
	 * 문의 삭제 (회원) : 본인 글이면서 답변대기 상태일 때만 삭제됨
	 * @return 삭제된 행의 개수 (0이면 삭제 안 됨)
	 */
	int delete(int no, String memberId);

	/**
	 * 문의 삭제 (관리자)
	 * @return 삭제된 행의 개수
	 */
	int deleteByAdmin(int no);

	/** 답변 등록/수정 */
	void updateAnswer(int no, String answer);
}
