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
import Enums.CouponType;
import daoInterfaces.Company_Coupon;
import db.ConnectionPool;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Company_CouponDBDAO implements Company_Coupon{
//	private Connection con;
	@Override
	public void CreateCoupon(Company company , Coupon coupon ) throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con=ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException("connection failed",e1);
		}
		String sql  = "insert into COMPANY_COUPON (COMP_ID , COUPON_ID) VALUES(?,?)";
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, company.getID());
			pstmt.setLong(2, coupon.getID());
			pstmt.executeUpdate();			
		} catch (SQLException  e) {
			throw new CouponSystemException("CREATE COMPANY FILED FAILED",e);
		}finally{
			if(con!=null){
				try {
					ConnectionPool.getInstance().returnConnection(con);					
				} catch (Exception  e) {
					e.printStackTrace();
				}
			}
		}
		
	}
	@Override
	public void removeCoupon(Coupon coupon)  throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
				try {
					con=ConnectionPool.getInstance().getConnection();
				} catch (SQLException e1) {
					throw new CouponSystemException("connection failed",e1);
				}
				String sql  = "delete from COMPANY_COUPON WHERE COUPON_ID=?";
				try {
					PreparedStatement pstmt = con.prepareStatement(sql);
					pstmt.setLong(1, coupon.getID());
					pstmt.executeUpdate();			
				} catch (SQLException  e) {
					throw new CouponSystemException("remove FAILED",e);
				}finally{
					if(con!=null){
						try {
							ConnectionPool.getInstance().returnConnection(con);					
						} catch (Exception  e) {
							e.printStackTrace();
						}
					}
				}
	}
	@Override
	public Collection<Coupon> getAllCoupons(Company company) throws CouponSystemException{
		// TODO Auto-generated method stub
		Connection con;
		try {
			con=ConnectionPool.getInstance().getConnection();
		} catch (SQLException e1) {
			throw new CouponSystemException("connection failed" ,e1);
		}
		String sql="SELECT  e.ID, TITLE ,START_DATE , END_DATE , AMOUNT, type , MESSAGE ,PRICE ,IMAGE    FROM COUPON e JOIN COMPANY_COUPON r ON e.id=r.COUPON_ID JOIN COMPANY c ON c.id=r.COMP_ID AND c.ID=?";
		ArrayList<Coupon> CouponsList= new ArrayList<Coupon>();
		try {
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setLong(1, company.getID());
			ResultSet rs= pstmt.executeQuery();
			Coupon coupon = null;
			while(rs.next()){
				java.util.Date start_date = new java.util.Date(rs.getDate("START_DATE").getTime());
				java.util.Date end_date = new java.util.Date(rs.getDate("END_DATE").getTime());
				coupon=new Coupon(rs.getString("TITLE"), start_date , end_date , rs.getInt("AMOUNT") , CouponType.valueOf(rs.getString("TYPE")),rs.getString("MESSAGE"),rs.getDouble("PRICE"),rs.getString("IMAGE"));
				coupon.setID(rs.getLong("ID"));
				CouponsList.add(coupon);
			};
			return CouponsList;
		} catch (SQLException  e) {
			throw new CouponSystemException("get Couponsfailed FAILED",e);
		}finally{
			if(con!=null){
				try {
					ConnectionPool.getInstance().returnConnection(con);					
				} catch (Exception  e) {
					e.printStackTrace();
				}
			}
		}
	}
	@Override
	public Collection<Coupon> getAllCouponsByType(Company company, Coupon coupon)throws CouponSystemException {
		// TODO Auto-generated method stub
		Connection con;
				try {
					con=ConnectionPool.getInstance().getConnection();
				} catch (SQLException e1) {
					throw new CouponSystemException("connection failed",e1);
				}
				String sql="SELECT  e.ID, TITLE ,START_DATE , END_DATE , AMOUNT, type , MESSAGE ,PRICE ,IMAGE    FROM COUPON e JOIN Company_Coupon r ON e.id=r.COUPON_ID JOIN Company c ON c.id=r.comp_ID AND c.ID=? AND e.type = ?";
				ArrayList<Coupon> CouponsList= new ArrayList<Coupon>();
				try {
					PreparedStatement pstmt = con.prepareStatement(sql);
					pstmt.setLong(1, company.getID());
					System.out.println(company.getID());
					pstmt.setString(2, coupon.getTYPE().toString());
					ResultSet rs= pstmt.executeQuery();		
					int counter=0;
					Coupon Coupon = null;
					while(rs.next()){
						counter++;
						java.util.Date start_date = new java.util.Date(rs.getDate("START_DATE").getTime());
						java.util.Date end_date = new java.util.Date(rs.getDate("END_DATE").getTime());
						Coupon=new Coupon(rs.getString("TITLE"), start_date , end_date , rs.getInt("AMOUNT") , CouponType.valueOf(rs.getString("TYPE")),rs.getString("MESSAGE"),rs.getDouble("PRICE"),rs.getString("IMAGE"));
						Coupon.setID(rs.getLong("ID"));
						CouponsList.add(Coupon);
					};
					System.out.println(counter);
					return CouponsList;
				} catch (SQLException  e) {
					throw new CouponSystemException("get Coupons failed FAILED",e);
				}finally{
					if(con!=null){
						try {
							ConnectionPool.getInstance().returnConnection(con);					
						} catch (Exception  e) {
							e.printStackTrace();
						}
					}
				}
	}

	
 
}
