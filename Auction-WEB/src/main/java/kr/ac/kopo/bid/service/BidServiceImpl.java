package kr.ac.kopo.bid.service;

import java.util.List;

import kr.ac.kopo.bid.dao.BidDAO;
import kr.ac.kopo.bid.dao.BidDAOImpl;
import kr.ac.kopo.bid.vo.BidVO;
import kr.ac.kopo.item.dao.ItemDAO;
import kr.ac.kopo.item.dao.ItemDAOImpl;
import kr.ac.kopo.item.vo.ItemVO;

public class BidServiceImpl implements BidService {

	private BidDAO bidDao;
	private ItemDAO itemDao;

	public BidServiceImpl() {
		bidDao = new BidDAOImpl();
		itemDao = new ItemDAOImpl();
	}

	@Override
	public String bid(BidVO bid) {

		ItemVO item = itemDao.findByNo(bid.getItemNo());

		if (item == null) {
			return "존재하지 않는 경매품입니다";
		}

		if (!"ONGOING".equals(item.getStatus())) {
			return "진행중인 경매가 아닙니다";
		}

		if (item.getBidCount() == 0) {
			// 첫 입찰 : 시작 가격 이상이어야 함
			if (bid.getPrice() < item.getStartPrice()) {
				return "시작 가격(" + item.getStartPrice() + "원) 이상으로 입찰해야 합니다";
			}
		} else {
			// 현재 최고가보다 높아야 함
			if (bid.getPrice() <= item.getCurrentPrice()) {
				return "현재 최고가(" + item.getCurrentPrice() + "원)보다 높은 금액으로 입찰해야 합니다";
			}
		}

		bidDao.save(bid);
		return null;
	}

	@Override
	public List<BidVO> getMyBidList(String memberId) {
		return bidDao.findByMember(memberId);
	}

	@Override
	public List<BidVO> getBidListByItem(int itemNo) {
		return bidDao.findByItem(itemNo);
	}

	@Override
	public int getMyBidCount(String memberId) {
		return bidDao.countByMember(memberId);
	}

	@Override
	public List<BidVO> getMyBidPage(String memberId, int startRow, int endRow) {
		return bidDao.findByMemberPage(memberId, startRow, endRow);
	}

	@Override
	public int getBidCountByItem(int itemNo) {
		return bidDao.countByItem(itemNo);
	}

	@Override
	public List<BidVO> getBidPageByItem(int itemNo, int startRow, int endRow) {
		return bidDao.findByItemPage(itemNo, startRow, endRow);
	}

	@Override
	public void cancelBid(int no) {
		bidDao.delete(no);
	}

}
