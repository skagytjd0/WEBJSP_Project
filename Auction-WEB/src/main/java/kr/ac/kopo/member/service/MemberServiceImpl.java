package kr.ac.kopo.member.service;

import java.util.List;

import kr.ac.kopo.member.dao.MemberDAO;
import kr.ac.kopo.member.dao.MemberDAOImpl;
import kr.ac.kopo.member.vo.MemberVO;

public class MemberServiceImpl implements MemberService {

	private MemberDAO memberDao;

	public MemberServiceImpl() {
		memberDao = new MemberDAOImpl();
	}

	@Override
	public boolean join(MemberVO member) {

		// 아이디 중복 검사
		if (memberDao.findById(member.getId()) != null) {
			return false;
		}

		memberDao.save(member);
		return true;
	}

	@Override
	public MemberVO login(String id, String password) {

		MemberVO member = memberDao.findById(id);

		if (member == null || !member.getPassword().equals(password)) {
			return null;
		}

		return member;
	}

	@Override
	public MemberVO getMember(String id) {
		return memberDao.findById(id);
	}

	@Override
	public List<MemberVO> getMemberList() {
		return memberDao.findAll();
	}

	@Override
	public int getMemberCount() {
		return memberDao.countAll();
	}

	@Override
	public List<MemberVO> getMemberPage(int startRow, int endRow) {
		return memberDao.findAllPage(startRow, endRow);
	}

	@Override
	public void modifyMember(MemberVO member) {
		memberDao.update(member);
	}

	@Override
	public void modifyMemberByAdmin(MemberVO member) {
		memberDao.updateByAdmin(member);
	}

	@Override
	public void withdraw(String id) {
		// 입찰/낙찰/문의 기록이 회원을 참조하므로 행을 지우지 않고 상태만 변경
		memberDao.updateStatus(id, "LEFT");
	}

	@Override
	public void ban(String id) {
		memberDao.updateStatus(id, "BANNED");
	}

}
