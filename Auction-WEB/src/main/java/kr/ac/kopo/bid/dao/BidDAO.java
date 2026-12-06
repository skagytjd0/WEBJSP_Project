package kr.ac.kopo.bid.dao;

import java.util.List;

import kr.ac.kopo.bid.vo.BidVO;

public interface BidDAO {

	/** 입찰 저장 */
	void save(BidVO bid);

	/** 회원 한 명의 입찰 내역 (최근 순) */
	List<BidVO> findByMember(String memberId);

	/** 상품 하나에 대한 입찰 내역 (입찰 금액 내림차순) */
	List<BidVO> findByItem(int itemNo);

	/** 회원 한 명의 입찰 건수 */
	int countByMember(String memberId);

	/** 회원 한 명의 입찰 내역 페이징 조회 */
	List<BidVO> findByMemberPage(String memberId, int startRow, int endRow);

	/** 상품 하나에 대한 입찰 건수 */
	int countByItem(int itemNo);

	/** 상품 하나에 대한 입찰 내역 페이징 조회 */
	List<BidVO> findByItemPage(int itemNo, int startRow, int endRow);

	/** 입찰 한 건 삭제 */
	void delete(int no);
}
