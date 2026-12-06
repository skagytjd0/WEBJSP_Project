package kr.ac.kopo.inquiry.service;

import java.util.List;

import kr.ac.kopo.inquiry.vo.InquiryVO;

public interface InquiryService {

	void addInquiry(InquiryVO inquiry);
	List<InquiryVO> getInquiryList();
	List<InquiryVO> getMyInquiryList(String memberId);
	int getInquiryCount();
	List<InquiryVO> getInquiryPage(int startRow, int endRow);
	int getMyInquiryCount(String memberId);
	List<InquiryVO> getMyInquiryPage(String memberId, int startRow, int endRow);
	InquiryVO getInquiry(int no);

	/** 문의 수정. 본인 글이 아니거나 이미 답변이 달렸으면 false */
	boolean modifyInquiry(InquiryVO inquiry);

	/** 문의 삭제 (회원). 본인 글이 아니거나 이미 답변이 달렸으면 false */
	boolean removeInquiry(int no, String memberId);

	/** 문의 삭제 (관리자) */
	boolean removeInquiryByAdmin(int no);

	void answer(int no, String answer);
}
