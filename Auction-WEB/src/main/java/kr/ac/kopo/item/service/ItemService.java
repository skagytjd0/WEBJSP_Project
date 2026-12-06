package kr.ac.kopo.item.service;

import java.util.List;

import kr.ac.kopo.item.vo.ItemVO;

public interface ItemService {

	void addItem(ItemVO item);
	List<ItemVO> getOngoingList();
	List<ItemVO> getAllList();
	int getOngoingCount();
	List<ItemVO> getOngoingPage(int startRow, int endRow);
	int getAllCount();
	List<ItemVO> getAllPage(int startRow, int endRow);
	ItemVO getItem(int no);

	/** 경매 취소. 진행중인 경매가 아니면 false */
	boolean cancelItem(int no);
}
