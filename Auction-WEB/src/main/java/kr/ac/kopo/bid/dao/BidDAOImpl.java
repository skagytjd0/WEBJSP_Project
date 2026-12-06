package kr.ac.kopo.bid.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.bid.vo.BidVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_bid 입찰 CRUD
 */
public class BidDAOImpl implements BidDAO {

	// 입찰 + 상품명 (t_item과 JOIN)
	private static final String SELECT_SQL =
			"select b.no, b.item_no, i.name as item_name, b.member_id, b.price "
			+ "     , to_char(b.bid_date, 'yyyy-mm-dd hh24:mi') as bid_date "
			+ "  from t_bid b "
			+ "  join t_item i on b.item_no = i.no ";

	private BidVO toBid(ResultSet rs) throws Exception {
		BidVO bid = new BidVO();
		bid.setNo(rs.getInt("no"));
		bid.setItemNo(rs.getInt("item_no"));
		bid.setItemName(rs.getString("item_name"));
		bid.setMemberId(rs.getString("member_id"));
		bid.setPrice(rs.getInt("price"));
		bid.setBidDate(rs.getString("bid_date"));
		return bid;
	}

	@Override
	public void save(BidVO bid) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "insert into t_bid(no, item_no, member_id, price) ";
			       sql += " values(seq_t_bid_no.nextval, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, bid.getItemNo());
			pstmt.setString(2, bid.getMemberId());
			pstmt.setInt(3, bid.getPrice());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public List<BidVO> findByMember(String memberId) {

		List<BidVO> bidList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where b.member_id = ? order by b.no desc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bidList.add(toBid(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return bidList;
	}

	@Override
	public List<BidVO> findByItem(int itemNo) {

		List<BidVO> bidList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 입찰 금액 내림차순
			String sql = SELECT_SQL + " where b.item_no = ? order by b.price desc, b.no ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bidList.add(toBid(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return bidList;
	}

	@Override
	public int countByMember(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_bid where member_id = ? ";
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
	public List<BidVO> findByMemberPage(String memberId, int startRow, int endRow) {

		List<BidVO> bidList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " where b.member_id = ? order by b.no desc ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, endRow);
			pstmt.setInt(3, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bidList.add(toBid(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return bidList;
	}

	@Override
	public int countByItem(int itemNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "select count(*) from t_bid where item_no = ? ";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);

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
	public List<BidVO> findByItemPage(int itemNo, int startRow, int endRow) {

		List<BidVO> bidList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + SELECT_SQL + " where b.item_no = ? order by b.price desc, b.no ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, itemNo);
			pstmt.setInt(2, endRow);
			pstmt.setInt(3, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bidList.add(toBid(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return bidList;
	}

	@Override
	public void delete(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = "delete from t_bid where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

}
