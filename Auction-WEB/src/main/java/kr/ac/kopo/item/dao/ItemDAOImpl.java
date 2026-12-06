package kr.ac.kopo.item.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.item.vo.ItemVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_item 경매품 CRUD
 */
public class ItemDAOImpl implements ItemDAO {

	// 경매품 + 현재 최고 입찰가 + 입찰 건수를 함께 조회 (입찰이 없으면 최고가는 0)
	private static final String SELECT_SQL =
			"select i.no, i.name, i.description, i.start_price, i.status "
			+ "     , to_char(i.reg_date, 'yyyy-mm-dd') as reg_date "
			+ "     , nvl((select max(b.price) from t_bid b where b.item_no = i.no), 0) as current_price "
			+ "     , (select count(*) from t_bid b where b.item_no = i.no) as bid_count "
			+ "  from t_item i ";

	private ItemVO toItem(ResultSet rs) throws Exception {
		ItemVO item = new ItemVO();
		item.setNo(rs.getInt("no"));
		item.setName(rs.getString("name"));
		item.setDescription(rs.getString("description"));
		item.setStartPrice(rs.getInt("start_price"));
		item.setStatus(rs.getString("status"));
		item.setRegDate(rs.getString("reg_date"));
		item.setCurrentPrice(rs.getInt("current_price"));
		item.setBidCount(rs.getInt("bid_count"));
		return item;
	}

	/**
	 * 목록 조회 공통 코드
	 */
	private List<ItemVO> findList(String sql) {

		List<ItemVO> itemList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			pstmt = conn.prepareStatement(sql);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				itemList.add(toItem(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return itemList;
	}

	@Override
	public void save(ItemVO item) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "insert into t_item(no, name, description, start_price) ";
			       sql += " values(seq_t_item_no.nextval, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, item.getName());
			pstmt.setString(2, item.getDescription());
			pstmt.setInt(3, item.getStartPrice());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public List<ItemVO> findOngoing() {
		return findList(SELECT_SQL + " where i.status = 'ONGOING' order by i.no desc ");
	}

	@Override
	public List<ItemVO> findAll() {
		return findList(SELECT_SQL + " order by i.no desc ");
	}

	private int countBySql(String sql) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();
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

	private List<ItemVO> findPageList(String innerSql, int startRow, int endRow) {

		List<ItemVO> itemList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "select * ";
			       sql += "  from ( ";
			       sql += "      select rownum as rnum, a.* ";
			       sql += "        from ( " + innerSql + " ) a ";
			       sql += "       where rownum <= ? ";
			       sql += "  ) ";
			       sql += " where rnum >= ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, endRow);
			pstmt.setInt(2, startRow);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				itemList.add(toItem(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return itemList;
	}

	@Override
	public int countOngoing() {
		return countBySql("select count(*) from t_item where status = 'ONGOING' ");
	}

	@Override
	public List<ItemVO> findOngoingPage(int startRow, int endRow) {
		return findPageList(SELECT_SQL + " where i.status = 'ONGOING' order by i.no desc ", startRow, endRow);
	}

	@Override
	public int countAll() {
		return countBySql("select count(*) from t_item ");
	}

	@Override
	public List<ItemVO> findAllPage(int startRow, int endRow) {
		return findPageList(SELECT_SQL + " order by i.no desc ", startRow, endRow);
	}

	@Override
	public ItemVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql = SELECT_SQL + " where i.no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return toItem(rs);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public void updateStatus(int no, String status) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			String sql  = "update t_item ";
			       sql += "   set status = ? ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, status);
			pstmt.setInt(2, no);

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

}
