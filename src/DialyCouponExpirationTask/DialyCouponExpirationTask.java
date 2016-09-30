package DialyCouponExpirationTask;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;


import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
import db.ConnectionPool;
import dbdao.Company_CouponDBDAO;
import dbdao.CouponDBDAO;
import dbdao.Customer_CouponDBDAO;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class DialyCouponExpirationTask implements Runnable {
	
	Connection con= null;
	private volatile boolean running = true;
	private Thread thread =null;
	public DialyCouponExpirationTask() {
		
		try {
			con= ConnectionPool.getInstance().getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public  void run() {
		while(running){
			try {
				System.out.println("hellow");
				this.removeCouponEndExpiration();
				Thread.sleep(TimeUnit.MILLISECONDS.convert(1, TimeUnit.SECONDS));
			} catch (InterruptedException e) {
				System.out.println("task interrupted");
				break;
			}
		}
	}
	public void removeCouponEndExpiration(){
		
		try {
			CouponDBDAO CouponDBDAO = new CouponDBDAO();
			ArrayList<Coupon>  AllCoupons = (ArrayList)CouponDBDAO.getAllCoupon();
			for(Coupon Coupon : AllCoupons){
				System.out.println(""+Coupon.ExpiredCoupon());
				if(Coupon.ExpiredCoupon()){
					CouponDBDAO.removeCoupon(Coupon);
					Company_CouponDBDAO Company_CouponDBDAO=new Company_CouponDBDAO();
					Customer_CouponDBDAO Customer_CouponDBDAO =new Customer_CouponDBDAO();
					Company_CouponDBDAO.removeCoupon(Coupon);
					Customer_CouponDBDAO.removeCoupon(Coupon);
					
				}
			}
		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void StopTask(){
		if(thread!=null){
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
			}
			thread.interrupt();
			this.running=false;
				
		}

	}
	public void Start(){
		thread= new Thread(new DialyCouponExpirationTask());
		thread.start();
	}
	
}
