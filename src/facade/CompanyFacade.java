package facade;

import java.util.Collection;

import dbdao.CompanyDBDAO;
import dbdao.CouponDBDAO;
import dbdao.Company_CouponDBDAO;
import Beans.Company;
import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class CompanyFacade implements CouponClientFacade {
	private Company company;
	public CompanyFacade() {
		// TODO Auto-generated constructor stub
	}
	public void createCoupon(Coupon coupon) throws CouponSystemException{
		CouponDBDAO CouponDBDAO = new CouponDBDAO();
		Company_CouponDBDAO Company_CouponDBDAO= new Company_CouponDBDAO();
		try {
			CouponDBDAO.createCoupon(coupon);
			Company_CouponDBDAO.CreateCoupon(company, coupon);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("CREATE COUPON ERROR : CompanyFacade.CLASS",e);
		}
	}
	public void removeCoupon(Coupon coupon) throws CouponSystemException{
		CouponDBDAO CouponDBDAO= new CouponDBDAO();
		Company_CouponDBDAO Company_CouponDBDAO= new Company_CouponDBDAO();
		try {
			Company_CouponDBDAO.removeCoupon(coupon);
			CouponDBDAO.removeCoupon(coupon);
			
		} catch (CouponSystemException e) {
			throw new CouponSystemException("REMOVE COUPON ERROR : CompanyFacade.CLASS",e);
		}
	}
	public void updateCoupon(Coupon coupon) throws CouponSystemException{
		CouponDBDAO CouponDBDAO = new CouponDBDAO();
		try {
			CouponDBDAO.updateCoupon(coupon);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("UPDATE COUPON ERROR : CompanyFacade.CLASS",e);
		}
	}
	public Coupon getCoupon(int id) throws CouponSystemException{
		CouponDBDAO CouponDBDAO = new CouponDBDAO();
		Coupon couponBack=null;
		try {
			couponBack=CouponDBDAO.getCoupon(id);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("GET COUPON BY ID ERROR : CompanyFacade.CLASS",e);
		}
		return couponBack;
	}
	public Collection<Coupon> getAllCoupon() throws CouponSystemException{
		Company_CouponDBDAO Company_CouponDBDAO = new Company_CouponDBDAO();
		Collection<Coupon> couponList=null;
		try {
			couponList=Company_CouponDBDAO.getAllCoupons(this.company);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("GET ALL COUPONS ERROR : CompanyFacade.CLASS",e);
		}
		return couponList;
	}
	public Collection<Coupon> getCouponByType(Coupon Coupon) throws CouponSystemException{
		Company_CouponDBDAO Company_CouponDBDAO= new Company_CouponDBDAO();
		Collection<Coupon> couponList=null;
		try {
			couponList=Company_CouponDBDAO.getAllCouponsByType(this.company,Coupon);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("GET COUPON BY TYPE ERROR : CompanyFacade.CLASS",e);
		}
		return couponList;
	}
	
	@Override
	public CouponClientFacade Login(String name, String password, ClientType type) throws CouponSystemException {
		CompanyDBDAO CompanyDBDAO= new CompanyDBDAO();
		try {
			if(CompanyDBDAO.login(name, password)){
				
				this.company=CompanyDBDAO.getCompany(name);
				return this;
			}else{
				throw new CouponSystemException("USERNAME OR PASS WRONG : LOGIN ERROR :CompanyFacade.CLASS ");
			}
		} catch (CouponSystemException e) {
			
			throw new CouponSystemException("LOGIN ERROR : CompanyFacade.CLASS",e);
		}
	    
		
	}
	@Override
	public String toString() {
		return "CompanyFacade []";
	}

}
