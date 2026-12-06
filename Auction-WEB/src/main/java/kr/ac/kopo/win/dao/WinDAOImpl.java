package kr.ac.kopo.win.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;
import kr.ac.kopo.win.vo.WinVO;

/**
 * ORACLE DB에서 t_win 낙찰 CRUD
 */
public class WinDAOImpl implements WinDAO {

	// 낙찰 + 상품명 (t_item과 JOIN)
	private static final String SELECT_SQL =
			"select w.no, w.item_no, i.name as item_name, w.member_id, w.price, w.paid "
			+ "     , to_char(w.win_date, 'yyyy-mm-dd') as win_date "
			+ "  from t_win w "
			+ "  join t_item i on w.item_no = i.no ";

	private WinVO toWin(ResultSet rs) throws Exception {
		WinVO win = new WinVO();
		win.setNo(rs.getInt("no"));
		win.setItemNo(rs.getInt("item_no"));
		win.setItemName(rs.getString("item_name"));
		win.setMemberId(rs.getString("member_id"));
		win.setPrice(rs.getInt("price"));
		win.setPaid(rs.getString("paid"));
		win.setWinDate(rs.getString("win_date"));
		return win;
	}

	/**
	 * SQL 3개(조회, 낙찰 저장, 경매 마감)가 전부 성공하거나 전부 취소되어야 하므로
	 * 하나의 Connection에서 자동 커밋을 끄고 마지막에 commit (트랜잭션)
	 */
	@Override
	public String selectWinner(int itemNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();
			conn.setAutoCommit(false);

			// 1. 진행중인 경매의 최고가 입찰 조회 (같은 금액이면 먼저 입찰한 사람)
			String sql  = "select b.member_id, b.price ";
			       sql += "  from t_bid b ";
			       sql += "  join t_item i on b.item_no = i.no ";
			       sql += " where b.item_no = ? and i.status = 'ONGOING' ";
			       sql += " order by b.price desc, b.no ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);

			ResultSet rs = pstmt.executeQuery();
			if (!rs.next()) {
				return null;
			}

			String winnerId = rs.getString("member_id");
			int price = rs.getInt("price");
			pstmt.close();

			// 2. 낙찰 테이블에 저장
			sql  = "insert into t_win(no, item_no, member_id, price) ";
			sql += " values(seq_t_win_no.nextval, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);
			pstmt.setString(2, winnerId);
			pstmt.setInt(3, price);
			pstmt.executeUpdate();
			pstmt.close();

			// 3. 경매 마감 처리
			sql = "update t_item set status = 'CLOSED' where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);
			pstmt.executeUpdate();

			conn.commit();

			return winnerId;

		} catch (Exception e) {
			e.printStackTrace();
			rollback(conn);
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public List<WinVO> findByMember(String memberId) {

		List<WinVO> winList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where w.member_id = ? order by w.no desc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				winList.add(toWin(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return winList;
	}

	@Override
	public List<WinVO> findAll() {

		List<WinVO> winList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " order by w.no desc ";

			pstmt = conn.prepareStatement(sql);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				winList.add(toWin(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return winList;
	}

	@Override
	public int countByMember(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_win where member_id = ? ";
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
	public List<WinVO> findByMemberPage(String memberId, int startRow, int endRow) {

		List<WinVO> winList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " where w.member_id = ? order by w.no desc ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, endRow);
			pstmt.setInt(3, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				winList.add(toWin(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return winList;
	}

	@Override
	public int countAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_win ";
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
	public List<WinVO> findAllPage(int startRow, int endRow) {

		List<WinVO> winList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " order by w.no desc ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, endRow);
			pstmt.setInt(2, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				winList.add(toWin(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return winList;
	}

	@Override
	public void updatePaid(int no, String paid) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "update t_win set paid = ? where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, paid);
			pstmt.setInt(2, no);

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	/**
	 * 경매 상태 되돌리기 + 낙찰 삭제를 하나의 트랜잭션으로 처리
	 */
	@Override
	public void cancel(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();
			conn.setAutoCommit(false);

			// 1. 해당 낙찰의 경매를 다시 진행중으로 (낙찰 행을 지우기 전에 먼저 실행)
			String sql  = "update t_item set status = 'ONGOING' ";
			       sql += " where no = (select item_no from t_win where no = ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);
			pstmt.executeUpdate();
			pstmt.close();

			// 2. 낙찰 삭제
			sql = "delete from t_win where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);
			pstmt.executeUpdate();

			conn.commit();

		} catch (Exception e) {
			e.printStackTrace();
			rollback(conn);
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	private void rollback(Connection conn) {
		if (conn != null) {
			try {
				conn.rollback();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
