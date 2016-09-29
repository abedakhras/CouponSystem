package daoInterfaces;

import java.util.Collection;

import Beans.Company;
import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public interface  CompanyDAO {
	void createCompany(Company company) throws CouponSystemException;
	void removeCompany(Company company) throws CouponSystemException;
	void updateCompany(Company company)  throws CouponSystemException;
	Company getCompany(long ID)  throws CouponSystemException;;
	Company getCompany(String name) throws CouponSystemException;
	Collection <Company> getAllCompanies()  throws CouponSystemException;
	Collection <Coupon> getCoupons();
	boolean login(String compName ,String password) throws CouponSystemException;
	
}
