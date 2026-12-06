package kr.ac.kopo.item.dao;

import java.util.List;

import kr.ac.kopo.item.vo.ItemVO;

public interface ItemDAO {

	/** 경매품 저장 */
	void save(ItemVO item);

	/** 진행중인 경매품만 조회 */
	List<ItemVO> findOngoing();

	/** 전체 경매품 조회 (관리자용) */
	List<ItemVO> findAll();

	/** 진행중인 경매품 전체 건수 */
	int countOngoing();

	/** 진행중인 경매품 페이징 조회 */
	List<ItemVO> findOngoingPage(int startRow, int endRow);

	/** 전체 경매품 건수 (관리자용) */
	int countAll();

	/** 전체 경매품 페이징 조회 (관리자용) */
	List<ItemVO> findAllPage(int startRow, int endRow);

	/** 경매품 번호로 한 건 조회 (없으면 null) */
	ItemVO findByNo(int no);

	/** 경매품 상태 변경 (ONGOING, CLOSED, CANCELED) */
	void updateStatus(int no, String status);
}
