package dbdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import Beans.Company;
import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
import daoInterfaces.CompanyDAO;
import db.ConnectionPool;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */

public class CompanyDBDAO implements CompanyDAO {
//	private Connection con;

	@Override
	public void createCompany(Company Company) throws CouponSystemException {
		Connection con;
		// TODO Auto-generated method stub
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "insert into COMPANY (COMP_NAME , PASSWORD , EMAIL) VALUES(?,?,?)";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, Company.getComp_Name());
			pstmt.setString(2, Company.getPassWord());
			pstmt.setString(3, Company.getEmail());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw new CouponSystemException("CREATE COMPANY FILED FAILED", e);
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
	public void removeCompany(Company company) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "delete from COMPANY WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, company.getID());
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
	public void updateCompany(Company company) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "UPDATE  COMPANY SET COMP_NAME=? , PASSWORD=? ,EMAIL=? WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, company.getComp_Name());
			pstmt.setString(2, company.getPassWord());
			pstmt.setString(3, company.getEmail());
			pstmt.setLong(4, company.getID());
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
	public Company getCompany(String name) throws CouponSystemException {
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "select * from COMPANY   WHERE COMP_NAME=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, name);
			ResultSet rs = pstmt.executeQuery();
			Company comp = null;
			while (rs.next()) {
				comp = new Company(rs.getString("COMP_NAME"),
						rs.getString("PASSWORD"), rs.getString("EMAIL"));
				comp.setID(rs.getLong("ID"));
			}
			;
			return comp;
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
	public Company getCompany(long ID) throws CouponSystemException {
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "select * from COMPANY   WHERE ID=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, ID);
			ResultSet rs = pstmt.executeQuery();
			Company cust = null;
			while (rs.next()) {
				cust = new Company(rs.getString("COMP_NAME"),
						rs.getString("PASSWORD"), rs.getString("EMAIL"));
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
	public ArrayList<Company> getAllCompanies() throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "select * from COMPANY";
		ArrayList<Company> CompaniesList = new ArrayList<Company>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			Company Com = null;
			while (rs.next()) {
				Com = new Company(rs.getString("COMP_NAME"),
						rs.getString("PASSWORD"), rs.getString("EMAIL"));
				Com.setID(rs.getLong("ID"));
				CompaniesList.add(Com);
			}
			;
			return CompaniesList;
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
	public boolean login(String compName, String password)
			throws CouponSystemException {
		Connection con;
		try {
			con = ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException(
					"connection faild : CompanyDBDAO CLASS  ", e1);
		}
		String sql = "select * from COMPANY WHERE COMP_NAME=? AND PASSWORD=?";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, compName);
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
