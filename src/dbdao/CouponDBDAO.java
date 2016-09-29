package dbdao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
import Enums.CouponType;
import daoInterfaces.CouponDAO;
import db.ConnectionPool;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class CouponDBDAO implements CouponDAO {
	

	@Override
	public void createCoupon(Coupon Coupon) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "insert into Coupon (TITLE , START_DATE , END_DATE, AMOUNT, TYPE , MESSAGE , PRICE , IMAGE) VALUES(?,?,?,?,?,?,?,?)";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql,
					PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, Coupon.getTITLE());
			java.sql.Date startDate = new java.sql.Date(Coupon.getSTART_DATE()
					.getTime());
			pstmt.setDate(2, startDate);
			java.sql.Date endDate = new java.sql.Date(Coupon.getSTART_DATE()
					.getTime());
			pstmt.setDate(3, endDate);
			pstmt.setInt(4, Coupon.getAMOUNT());
			pstmt.setString(5, Coupon.getTYPE().toString());
			pstmt.setString(6, Coupon.getMESSAGE());
			pstmt.setDouble(7, Coupon.getPRICE());
			pstmt.setString(8, Coupon.getIMAGE());
			pstmt.executeUpdate();
			ResultSet keys = pstmt.getGeneratedKeys();
			keys.next();
			long id = keys.getLong(1);
			Coupon.setID(id);

		} catch (SQLException e) {
			throw new CouponSystemException("CREATE coupon FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public void removeCoupon(Coupon Coupon) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "delete from Coupon WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, Coupon.getID());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("remove Coupon  FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}

	@Override
	public void updateCoupon(Coupon Coupon) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "UPDATE  COUPON SET TITLE=? , START_DATE=? ,END_DATE=?,AMOUNT=?,TYPE=?,MESSAGE=?, PRICE=?, IMAGE=? WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, Coupon.getTITLE());
			java.sql.Date startDate = new java.sql.Date(Coupon.getSTART_DATE()
					.getTime());
			pstmt.setDate(2, startDate);
			java.sql.Date endDate = new java.sql.Date(Coupon.getEND_DATE()
					.getTime());
			pstmt.setDate(3, endDate);
			pstmt.setInt(4, Coupon.getAMOUNT());
			pstmt.setString(5, Coupon.getTYPE().toString());
			pstmt.setString(6, Coupon.getMESSAGE());
			pstmt.setDouble(7, Coupon.getPRICE());
			pstmt.setString(8, Coupon.getIMAGE());
			pstmt.setLong(9, Coupon.getID());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("Update Coupon FAILED1", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}

	public Coupon getCoupon(String name) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "select * from COUPON   WHERE TITLE=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, name);
			ResultSet rs = pstmt.executeQuery();
			Coupon coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				coupon.setID(rs.getLong("ID"));
			}
			;
			return coupon;
		} catch (SQLException e) {
			throw new CouponSystemException("getCouponById FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public Coupon getCoupon(long ID) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "select * from COUPON   WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, ID);
			ResultSet rs = pstmt.executeQuery();
			Coupon coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				coupon.setID(rs.getLong("ID"));
			}
			;
			return coupon;
		} catch (SQLException e) {
			throw new CouponSystemException("getCouponById FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public Collection<Coupon> getAllCoupon() throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "select * from Coupon";
		ArrayList<Coupon> CouponsList = new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			Coupon coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				coupon.setID(rs.getLong("ID"));
				CouponsList.add(coupon);
			}
			;
			return CouponsList;
		} catch (SQLException e) {
			throw new CouponSystemException("get Couponsfailed FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public Collection<Coupon> getCouponByType(Coupon Type)
			throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CouponDBDAO CLASS  ", e1);
		}
		String sql = "select * from Coupon WHERE TYPE=?";
		ArrayList<Coupon> CouponsList = new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, Type.getTYPE().toString());
			ResultSet rs = pstmt.executeQuery();
			Coupon coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				coupon.setID(rs.getLong("ID"));
				CouponsList.add(coupon);
			}
			;
			return CouponsList;
		} catch (SQLException e) {
			throw new CouponSystemException("get Couponsfailed FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

}
