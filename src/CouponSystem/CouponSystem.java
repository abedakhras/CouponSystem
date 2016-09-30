package CouponSystem;

/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
import java.sql.SQLException;

import db.ConnectionPool;
import CouponsExceptipn.CouponSystemException;
import DialyCouponExpirationTask.DialyCouponExpirationTask;
import Enums.ClientType;
import facade.AdminFacade;
import facade.CompanyFacade;
import facade.CouponClientFacade;
import facade.CustomerFacade;
public class CouponSystem {
	

	private static CouponSystem instance = null;
	private DialyCouponExpirationTask thread1 = null;
	private CouponSystem() {
		thread1 = new DialyCouponExpirationTask();
		thread1.Start();
	}
	public static CouponSystem getInstace(){
		if(instance==null){
			instance= new CouponSystem();
		}
		return instance;
	}
	public  CouponClientFacade login(String name , String password , ClientType type) throws CouponSystemException{
//		CouponClientFacade login=null;
		try {
			if(name.equals("admin") & password.equals("1234") & type.equals(ClientType.admin)){
				return new AdminFacade();
			}else if(type.equals(ClientType.company)){
				
				return new CompanyFacade().Login(name, password, type); 
			}else if(type.equals(ClientType.customer)){
				
				return new CustomerFacade().Login(name, password, type);
			}else{
				throw new CouponSystemException("LOGIN ERROR  CouponSystem.CLASS : ");
			}
		} catch (Exception e) {
			// TODO: handle exception
			throw new CouponSystemException("LOGIN ERROR  CouponSystem.CLASS : ");
		}			

	}
	public void Shutdown(){
		thread1.StopTask();
		try {
			ConnectionPool.getInstance().clossAllConnectios();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
}
