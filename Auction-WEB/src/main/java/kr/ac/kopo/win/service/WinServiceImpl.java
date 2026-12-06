package kr.ac.kopo.win.service;

import java.util.List;

import kr.ac.kopo.win.dao.WinDAO;
import kr.ac.kopo.win.dao.WinDAOImpl;
import kr.ac.kopo.win.vo.WinVO;

public class WinServiceImpl implements WinService {

	private WinDAO winDao;

	public WinServiceImpl() {
		winDao = new WinDAOImpl();
	}

	@Override
	public String selectWinner(int itemNo) {
		return winDao.selectWinner(itemNo);
	}

	@Override
	public List<WinVO> getMyWinList(String memberId) {
		return winDao.findByMember(memberId);
	}

	@Override
	public List<WinVO> getWinList() {
		return winDao.findAll();
	}

	@Override
	public int getMyWinCount(String memberId) {
		return winDao.countByMember(memberId);
	}

	@Override
	public List<WinVO> getMyWinPage(String memberId, int startRow, int endRow) {
		return winDao.findByMemberPage(memberId, startRow, endRow);
	}

	@Override
	public int getWinCount() {
		return winDao.countAll();
	}

	@Override
	public List<WinVO> getWinPage(int startRow, int endRow) {
		return winDao.findAllPage(startRow, endRow);
	}

	@Override
	public void changePaid(int no, String paid) {
		// Y 이외의 값은 전부 미결제(N)로 처리
		winDao.updatePaid(no, "Y".equals(paid) ? "Y" : "N");
	}

	@Override
	public void cancelWin(int no) {
		winDao.cancel(no);
	}

}
