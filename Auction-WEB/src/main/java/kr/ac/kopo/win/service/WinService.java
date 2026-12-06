package kr.ac.kopo.win.service;

import java.util.List;

import kr.ac.kopo.win.vo.WinVO;

public interface WinService {

	/** 낙찰자 선정. 낙찰자 아이디 반환 (선정 못하면 null) */
	String selectWinner(int itemNo);

	List<WinVO> getMyWinList(String memberId);
	List<WinVO> getWinList();
	int getMyWinCount(String memberId);
	List<WinVO> getMyWinPage(String memberId, int startRow, int endRow);
	int getWinCount();
	List<WinVO> getWinPage(int startRow, int endRow);
	void changePaid(int no, String paid);
	void cancelWin(int no);
}
