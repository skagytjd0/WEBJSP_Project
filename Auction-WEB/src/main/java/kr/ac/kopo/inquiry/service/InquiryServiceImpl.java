package kr.ac.kopo.inquiry.service;

import java.util.List;

import kr.ac.kopo.inquiry.dao.InquiryDAO;
import kr.ac.kopo.inquiry.dao.InquiryDAOImpl;
import kr.ac.kopo.inquiry.vo.InquiryVO;

public class InquiryServiceImpl implements InquiryService {

	private InquiryDAO inquiryDao;

	public InquiryServiceImpl() {
		inquiryDao = new InquiryDAOImpl();
	}

	@Override
	public void addInquiry(InquiryVO inquiry) {
		inquiryDao.save(inquiry);
	}

	@Override
	public List<InquiryVO> getInquiryList() {
		return inquiryDao.findAll();
	}

	@Override
	public List<InquiryVO> getMyInquiryList(String memberId) {
		return inquiryDao.findByMember(memberId);
	}

	@Override
	public int getInquiryCount() {
		return inquiryDao.countAll();
	}

	@Override
	public List<InquiryVO> getInquiryPage(int startRow, int endRow) {
		return inquiryDao.findAllPage(startRow, endRow);
	}

	@Override
	public int getMyInquiryCount(String memberId) {
		return inquiryDao.countByMember(memberId);
	}

	@Override
	public List<InquiryVO> getMyInquiryPage(String memberId, int startRow, int endRow) {
		return inquiryDao.findByMemberPage(memberId, startRow, endRow);
	}

	@Override
	public InquiryVO getInquiry(int no) {
		return inquiryDao.findByNo(no);
	}

	@Override
	public boolean modifyInquiry(InquiryVO inquiry) {
		return inquiryDao.update(inquiry) == 1;
	}

	@Override
	public boolean removeInquiry(int no, String memberId) {
		return inquiryDao.delete(no, memberId) == 1;
	}

	@Override
	public boolean removeInquiryByAdmin(int no) {
		return inquiryDao.deleteByAdmin(no) == 1;
	}

	@Override
	public void answer(int no, String answer) {
		inquiryDao.updateAnswer(no, answer);
	}

}
