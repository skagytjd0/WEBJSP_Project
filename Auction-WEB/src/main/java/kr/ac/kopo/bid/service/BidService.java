package kr.ac.kopo.bid.service;

import java.util.List;

import kr.ac.kopo.bid.vo.BidVO;

public interface BidService {

	/**
	 * 입찰
	 * @return 성공하면 null, 실패하면 실패 이유(화면에 보여줄 메세지)
	 */
	String bid(BidVO bid);

	List<BidVO> getMyBidList(String memberId);
	List<BidVO> getBidListByItem(int itemNo);
	int getMyBidCount(String memberId);
	List<BidVO> getMyBidPage(String memberId, int startRow, int endRow);
	int getBidCountByItem(int itemNo);
	List<BidVO> getBidPageByItem(int itemNo, int startRow, int endRow);
	void cancelBid(int no);
}
