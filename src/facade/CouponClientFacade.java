package facade;

import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public interface  CouponClientFacade {

	public CouponClientFacade Login(String name, String password, ClientType type) throws CouponSystemException ;
	public String toString();

}
