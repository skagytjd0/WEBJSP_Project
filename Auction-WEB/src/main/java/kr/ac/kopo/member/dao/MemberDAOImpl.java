package kr.ac.kopo.member.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_member 회원 CRUD
 */
public class MemberDAOImpl implements MemberDAO {

	private static final String SELECT_SQL =
			"select id, password, name, mobile, email, address, member_role, status "
			+ "     , to_char(reg_date, 'yyyy-mm-dd') as reg_date "
			+ "  from t_member ";

	/**
	 * ResultSet의 현재 행을 MemberVO로 변환
	 */
	private MemberVO toMember(ResultSet rs) throws Exception {
		MemberVO member = new MemberVO();
		member.setId(rs.getString("id"));
		member.setPassword(rs.getString("password"));
		member.setName(rs.getString("name"));
		member.setMobile(rs.getString("mobile"));
		member.setEmail(rs.getString("email"));
		member.setAddress(rs.getString("address"));
		member.setRole(rs.getString("member_role"));
		member.setStatus(rs.getString("status"));
		member.setRegDate(rs.getString("reg_date"));
		return member;
	}

	@Override
	public void save(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "insert into t_member(id, password, name, mobile, email, address) ";
			       sql += " values(?, ?, ?, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());
			pstmt.setString(4, member.getMobile());
			pstmt.setString(5, member.getEmail());
			pstmt.setString(6, member.getAddress());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public MemberVO findById(String id) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);

			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return toMember(rs);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public List<MemberVO> findAll() {

		List<MemberVO> memberList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " order by reg_date desc, id ";

			pstmt = conn.prepareStatement(sql);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				memberList.add(toMember(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return memberList;
	}

	@Override
	public int countAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_member ";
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
	public List<MemberVO> findAllPage(int startRow, int endRow) {

		List<MemberVO> memberList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " order by reg_date desc, id ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, endRow);
			pstmt.setInt(2, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				memberList.add(toMember(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return memberList;
	}

	@Override
	public void update(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "update t_member ";
			       sql += "   set password = ?, name = ?, mobile = ?, email = ?, address = ? ";
			       sql += " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getPassword());
			pstmt.setString(2, member.getName());
			pstmt.setString(3, member.getMobile());
			pstmt.setString(4, member.getEmail());
			pstmt.setString(5, member.getAddress());
			pstmt.setString(6, member.getId());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public void updateByAdmin(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 관리자 계정은 이 화면에서 바꾸지 못하게 member_role 조건 추가
			String sql  = "update t_member ";
			       sql += "   set name = ?, mobile = ?, email = ?, address = ?, status = ? ";
			       sql += " where id = ? and member_role = 'USER' ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getName());
			pstmt.setString(2, member.getMobile());
			pstmt.setString(3, member.getEmail());
			pstmt.setString(4, member.getAddress());
			pstmt.setString(5, member.getStatus());
			pstmt.setString(6, member.getId());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public void updateStatus(String id, String status) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "update t_member ";
			       sql += "   set status = ? ";
			       sql += " where id = ? and member_role = 'USER' ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, status);
			pstmt.setString(2, id);

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

}
