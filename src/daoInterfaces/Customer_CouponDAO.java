package daoInterfaces;

import java.util.Collection;

import Beans.Coupon;
import Beans.Customer;
import CouponsExceptipn.CouponSystemException;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public interface Customer_CouponDAO {
	public void PurchaseCoupon(Coupon Coupon  ,Customer Customer) throws CouponSystemException ;
	public Collection<Coupon> getAllPurchasedCoupons(Customer Customer) throws CouponSystemException;
	public void removeCoupon(Coupon Coupon) throws CouponSystemException;
	Collection<Coupon> getAllPurchasedCouponsByType(Customer customer,Coupon coupon) throws CouponSystemException;
	Collection<Coupon> getAllPurchasedCouponsByPrice(Customer customer,double price) throws CouponSystemException;
}
