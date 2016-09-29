package dbdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import Beans.Coupon;
import Beans.Customer;
import CouponsExceptipn.CouponSystemException;
import Enums.CouponType;
import daoInterfaces.Customer_CouponDAO;
import db.ConnectionPool;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Customer_CouponDBDAO implements Customer_CouponDAO {

	@Override
	public void PurchaseCoupon(Coupon Coupon, Customer Customer)
			throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : Customer_CouponDBDAO CLASS  ", e1);
		}
		String sql = "insert into CUSTOMER_COUPON (CUST_ID , COUPON_ID) VALUES(?,?)";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, Customer.getID());
			pstmt.setLong(2, Coupon.getID());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("PURCHASE COUPON FILED FAILED", e);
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
	public Collection<Coupon> getAllPurchasedCoupons(Customer customer)
			throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : Customer_CouponDBDAO CLASS  ", e1);
		}
		String sql = "SELECT  e.ID, TITLE ,START_DATE , END_DATE , AMOUNT, type , MESSAGE ,PRICE ,IMAGE    FROM COUPON e JOIN Customer_Coupon r ON e.id=r.COUPON_ID JOIN Customer c ON c.id=r.cust_ID AND c.ID=?";
		ArrayList<Coupon> CouponsList = new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, customer.getID());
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
			return CouponsList;
		} catch (SQLException e) {
			throw new CouponSystemException("get Coupons failed FAILED", e);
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
	public Collection<Coupon> getAllPurchasedCouponsByType(Customer customer,
			Coupon coupon) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : Customer_CouponDBDAO CLASS  ", e1);
		}
		String sql = "SELECT  e.ID, TITLE ,START_DATE , END_DATE , AMOUNT, type , MESSAGE ,PRICE ,IMAGE    FROM COUPON e JOIN Customer_Coupon r ON e.id=r.COUPON_ID JOIN Customer c ON c.id=r.cust_ID AND c.ID=? AND e.type = ?";
		ArrayList<Coupon> CouponsList = new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, customer.getID());
			pstmt.setString(2, coupon.getTYPE().toString());
			ResultSet rs = pstmt.executeQuery();
			Coupon Coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				Coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				Coupon.setID(rs.getLong("ID"));
				CouponsList.add(Coupon);
			}
			;
			return CouponsList;
		} catch (SQLException e) {
			throw new CouponSystemException("get Coupons failed FAILED", e);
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
	public Collection<Coupon> getAllPurchasedCouponsByPrice(Customer customer,
			double price) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : Customer_CouponDBDAO CLASS  ", e1);
		}
		String sql = "SELECT  e.ID, TITLE ,START_DATE , END_DATE , AMOUNT, type , MESSAGE ,PRICE ,IMAGE    FROM COUPON e JOIN Customer_Coupon r ON e.id=r.COUPON_ID JOIN Customer c ON c.id=r.cust_ID AND c.ID=? AND e.price = ?";
		ArrayList<Coupon> CouponsList = new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, customer.getID());
			pstmt.setDouble(2, price);
			ResultSet rs = pstmt.executeQuery();
			Coupon Coupon = null;
			while (rs.next()) {
				java.util.Date start_date = new java.util.Date(rs.getDate(
						"START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate(
						"END_DATE").getTime());
				Coupon = new Coupon(rs.getString("TITLE"), start_date,
						end_date, rs.getInt("AMOUNT"), CouponType.valueOf(rs
								.getString("TYPE")), rs.getString("MESSAGE"),
						rs.getDouble("PRICE"), rs.getString("IMAGE"));
				Coupon.setID(rs.getLong("ID"));
				CouponsList.add(Coupon);
			}
			;
			return CouponsList;
		} catch (SQLException e) {
			throw new CouponSystemException("get Coupons failed FAILED", e);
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
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : Customer_CouponDBDAO CLASS  ", e1);
		}
		String sql = "delete from Customer_COUPON WHERE COUPON_ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, Coupon.getID());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("remove FAILED", e);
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
