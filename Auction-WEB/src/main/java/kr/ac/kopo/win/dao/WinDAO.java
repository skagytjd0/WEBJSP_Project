package kr.ac.kopo.win.dao;

import java.util.List;

import kr.ac.kopo.win.vo.WinVO;

public interface WinDAO {

	/**
	 * 낙찰자 선정 : 최고가 입찰자 조회 + 낙찰 저장 + 경매 마감을 한 번에 처리
	 * @return 낙찰자 아이디. 진행중인 경매가 아니거나 입찰이 한 건도 없으면 null
	 */
	String selectWinner(int itemNo);

	/** 회원 한 명의 낙찰 목록 */
	List<WinVO> findByMember(String memberId);

	/** 전체 낙찰 내역 */
	List<WinVO> findAll();

	/** 회원 한 명의 낙찰 건수 */
	int countByMember(String memberId);

	/** 회원 한 명의 낙찰 목록 페이징 조회 */
	List<WinVO> findByMemberPage(String memberId, int startRow, int endRow);

	/** 전체 낙찰 건수 */
	int countAll();

	/** 전체 낙찰 내역 페이징 조회 */
	List<WinVO> findAllPage(int startRow, int endRow);

	/** 결제 상태 변경 (Y, N) */
	void updatePaid(int no, String paid);

	/** 낙찰 취소 : 낙찰 삭제 + 경매 상태를 진행중으로 되돌림 */
	void cancel(int no);
}
