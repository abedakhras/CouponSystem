package daoInterfaces;

import java.util.Collection;

import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public interface CouponDAO {
	void createCoupon(Coupon Coupon) throws CouponSystemException;
	void removeCoupon(Coupon Coupon) throws CouponSystemException;
	void updateCoupon(Coupon Coupon) throws CouponSystemException;
	Coupon getCoupon(long ID) throws CouponSystemException;
	Collection <Coupon> getAllCoupon() throws CouponSystemException;
	Collection <Coupon> getCouponByType(Coupon Type) throws CouponSystemException;
}
