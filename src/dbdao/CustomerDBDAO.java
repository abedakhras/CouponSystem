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
import daoInterfaces.CustomerDAO;
import db.ConnectionPool;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class CustomerDBDAO implements CustomerDAO {

	@Override
	public void createCustomer(Customer Customer) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "insert into Customer (CUST_NAME , PASSWORD) VALUES(?,?)";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, Customer.getCUST_NAME());
			pstmt.setString(2, Customer.getPASSWORD());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("CREATE FAILED", e);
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
	public void removeCustomer(Customer Customer) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "delete from Customer WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, Customer.getID());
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

	@Override
	public void updateCustomer(Customer Customer) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "UPDATE  Customer SET CUST_NAME=? , PASSWORD=?  WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, Customer.getCUST_NAME());
			pstmt.setString(2, Customer.getPASSWORD());
			pstmt.setLong(3, Customer.getID());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("Update FAILED", e);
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
	public Customer getCustomer(String name) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "select * from Customer   WHERE CUST_NAME=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, name);
			ResultSet rs = pstmt.executeQuery();
			Customer cust = null;
			while (rs.next()) {
				cust = new Customer(rs.getString("CUST_NAME"),
						rs.getString("PASSWORD"));
				cust.setID(rs.getLong("ID"));
			}
			;
			return cust;
		} catch (SQLException e) {
			throw new CouponSystemException("getCustomerById FAILED", e);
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
	public Customer getCustomer(long ID) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "select * from Customer   WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, ID);
			ResultSet rs = pstmt.executeQuery();
			Customer cust = null;
			while (rs.next()) {
				cust = new Customer(rs.getString("CUST_NAME"),
						rs.getString("PASSWORD"));
				cust.setID(rs.getLong("ID"));
			}
			;
			return cust;
		} catch (SQLException e) {
			throw new CouponSystemException("getCustomerById FAILED", e);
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
	public ArrayList<Customer> getAllCustomer() throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "select * from Customer";
		ArrayList<Customer> CustomerList = new ArrayList<Customer>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			Customer cust = null;
			while (rs.next()) {
				cust = new Customer(rs.getString("CUST_NAME"),
						rs.getString("PASSWORD"));
				cust.setID(rs.getLong("ID"));
				CustomerList.add(cust);
			}
			;
			return CustomerList;
		} catch (SQLException e) {
			throw new CouponSystemException("getCustomerById FAILED", e);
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
	public Collection<Coupon> getCoupons() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean login(String custName, String password)
			throws CouponSystemException {
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CustomerDBDAO CLASS  ", e1);
		}
		String sql = "select * from Customer WHERE CUST_NAME=? AND PASSWORD=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, custName);
			pstmt.setString(2, password);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next() == true) {
				return true;
			}
		} catch (SQLException e) {
			throw new CouponSystemException("Login FAILED", e);
		} finally {
			if (con != null) {
				try {
					ConnectionPool.getInstance().returnConnection(con);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return false;
	}

}
