package kr.ac.kopo.item.service;

import java.util.List;

import kr.ac.kopo.item.dao.ItemDAO;
import kr.ac.kopo.item.dao.ItemDAOImpl;
import kr.ac.kopo.item.vo.ItemVO;

public class ItemServiceImpl implements ItemService {

	private ItemDAO itemDao;

	public ItemServiceImpl() {
		itemDao = new ItemDAOImpl();
	}

	@Override
	public void addItem(ItemVO item) {
		itemDao.save(item);
	}

	@Override
	public List<ItemVO> getOngoingList() {
		return itemDao.findOngoing();
	}

	@Override
	public List<ItemVO> getAllList() {
		return itemDao.findAll();
	}

	@Override
	public int getOngoingCount() {
		return itemDao.countOngoing();
	}

	@Override
	public List<ItemVO> getOngoingPage(int startRow, int endRow) {
		return itemDao.findOngoingPage(startRow, endRow);
	}

	@Override
	public int getAllCount() {
		return itemDao.countAll();
	}

	@Override
	public List<ItemVO> getAllPage(int startRow, int endRow) {
		return itemDao.findAllPage(startRow, endRow);
	}

	@Override
	public ItemVO getItem(int no) {
		return itemDao.findByNo(no);
	}

	@Override
	public boolean cancelItem(int no) {

		ItemVO item = itemDao.findByNo(no);

		// 이미 마감(낙찰)됐거나 취소된 경매는 취소할 수 없음
		if (item == null || !"ONGOING".equals(item.getStatus())) {
			return false;
		}

		// 입찰 기록은 남겨두고 상태만 변경 (무효화)
		itemDao.updateStatus(no, "CANCELED");
		return true;
	}

}
