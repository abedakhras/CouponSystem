package daoInterfaces;


import java.util.ArrayList;
import java.util.Collection;

import Beans.Coupon;
import Beans.Customer;
import CouponsExceptipn.CouponSystemException;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public interface CustomerDAO {
	void createCustomer (Customer Customer) throws  CouponSystemException ;
	void removeCustomer(Customer Customer) throws  CouponSystemException;
	void updateCustomer(Customer Customer)  throws  CouponSystemException;
	Customer getCustomer(long ID) throws CouponSystemException;
	ArrayList <Customer> getAllCustomer() throws CouponSystemException ;
	Collection <Coupon> getCoupons();
	boolean login(String custName , String password) throws CouponSystemException;
	Customer getCustomer(String name) throws CouponSystemException;
	
}
