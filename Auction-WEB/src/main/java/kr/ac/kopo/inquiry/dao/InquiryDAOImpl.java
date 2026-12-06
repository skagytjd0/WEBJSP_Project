package kr.ac.kopo.inquiry.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.inquiry.vo.InquiryVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_inquiry 고객문의 CRUD
 */
public class InquiryDAOImpl implements InquiryDAO {

	private static final String SELECT_SQL =
			"select no, member_id, title, content, answer, status "
			+ "     , to_char(reg_date, 'yyyy-mm-dd') as reg_date "
			+ "     , to_char(answer_date, 'yyyy-mm-dd') as answer_date "
			+ "  from t_inquiry ";

	private InquiryVO toInquiry(ResultSet rs) throws Exception {
		InquiryVO inquiry = new InquiryVO();
		inquiry.setNo(rs.getInt("no"));
		inquiry.setMemberId(rs.getString("member_id"));
		inquiry.setTitle(rs.getString("title"));
		inquiry.setContent(rs.getString("content"));
		inquiry.setAnswer(rs.getString("answer"));
		inquiry.setStatus(rs.getString("status"));
		inquiry.setRegDate(rs.getString("reg_date"));
		inquiry.setAnswerDate(rs.getString("answer_date"));
		return inquiry;
	}

	@Override
	public void save(InquiryVO inquiry) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "insert into t_inquiry(no, member_id, title, content) ";
			       sql += " values(seq_t_inquiry_no.nextval, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, inquiry.getMemberId());
			pstmt.setString(2, inquiry.getTitle());
			pstmt.setString(3, inquiry.getContent());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public List<InquiryVO> findAll() {

		List<InquiryVO> inquiryList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " order by no desc ";

			pstmt = conn.prepareStatement(sql);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				inquiryList.add(toInquiry(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return inquiryList;
	}

	@Override
	public List<InquiryVO> findByMember(String memberId) {

		List<InquiryVO> inquiryList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where member_id = ? order by no desc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				inquiryList.add(toInquiry(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return inquiryList;
	}

	@Override
	public int countAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_inquiry ";
			pstmt = conn.prepareStatement(sql);

			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public List<InquiryVO> findAllPage(int startRow, int endRow) {

		List<InquiryVO> inquiryList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " order by no desc ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, endRow);
			pstmt.setInt(2, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				inquiryList.add(toInquiry(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return inquiryList;
	}

	@Override
	public int countByMember(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_inquiry where member_id = ? ";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public List<InquiryVO> findByMemberPage(String memberId, int startRow, int endRow) {

		List<InquiryVO> inquiryList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " where member_id = ? order by no desc ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, endRow);
			pstmt.setInt(3, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				inquiryList.add(toInquiry(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return inquiryList;
	}

	@Override
	public InquiryVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return toInquiry(rs);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public int update(InquiryVO inquiry) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 본인 글 + 답변대기 상태일 때만 수정
			String sql  = "update t_inquiry ";
			       sql += "   set title = ?, content = ? ";
			       sql += " where no = ? and member_id = ? and status = 'WAIT' ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, inquiry.getTitle());
			pstmt.setString(2, inquiry.getContent());
			pstmt.setInt(3, inquiry.getNo());
			pstmt.setString(4, inquiry.getMemberId());

			return pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public int delete(int no, String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "delete from t_inquiry ";
			       sql += " where no = ? and member_id = ? and status = 'WAIT' ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);
			pstmt.setString(2, memberId);

			return pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public int deleteByAdmin(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "delete from t_inquiry where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			return pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public void updateAnswer(int no, String answer) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "update t_inquiry ";
			       sql += "   set answer = ?, status = 'DONE', answer_date = sysdate ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, answer);
			pstmt.setInt(2, no);

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

}
