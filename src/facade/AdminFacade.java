package facade;

import java.util.Collection;

import dbdao.CompanyDBDAO;
import dbdao.CustomerDBDAO;
import Beans.Company;
import Beans.Customer;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class AdminFacade implements  CouponClientFacade{
	 
	@Override
	public CouponClientFacade Login(String name, String password, ClientType type) {
		System.out.println("AdminFacade");
		CouponClientFacade ClientType=null;
		if(name=="admin" && password=="1234"){
			ClientType= this;
		}
		return ClientType;
	} 
	
	public AdminFacade() {
		// TODO Auto-generated constructor stub
	}
	

	public void addCompany(Company company) throws CouponSystemException{
		CompanyDBDAO CompanyDBDAO = new CompanyDBDAO();
		try {
			CompanyDBDAO.createCompany(company);			
		} catch (CouponSystemException e) {
			throw new CouponSystemException("add company ERROR :AdminFacade.CLASS ",e);
		}
	}
	public void removeCompany(Company company) throws CouponSystemException{
		CompanyDBDAO CompanyDBDAO = new CompanyDBDAO();
		try {
			CompanyDBDAO.removeCompany(company);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("remove company ERROR :AdminFacade.CLASS ",e);
		}
	}
	public void updateCompany(Company company) throws CouponSystemException{
		CompanyDBDAO CompanyDBDAO = new CompanyDBDAO();
		try {
			CompanyDBDAO.updateCompany(company);			
		} catch (CouponSystemException e) {
			throw new CouponSystemException("update company ERROR :AdminFacade.CLASS",e);
		}
	}
	
	public Company getCompany(int id) throws CouponSystemException{
		CompanyDBDAO CompanyDBDAO = new CompanyDBDAO();
		try {
			return CompanyDBDAO.getCompany(id);			
		} catch (CouponSystemException e) {
			throw new CouponSystemException("getCompany by id ERROR :AdminFacade.CLASS",e);
		}
		
	}
	public Collection<Company> getAllCompanies() throws CouponSystemException {
		CompanyDBDAO CompanyDBDAO = new CompanyDBDAO();
		Collection<Company> CompaniesList=null;
		try {
			CompaniesList= CompanyDBDAO.getAllCompanies();
		} catch (CouponSystemException e) {
			throw new CouponSystemException("getAllCompanies  ERROR :AdminFacade.CLASS",e);
		}
		return CompaniesList;
 	}
	public void createCustomer(Customer Customer ) throws CouponSystemException{
		CustomerDBDAO CustomerDBDAO=new CustomerDBDAO();
		try {
			CustomerDBDAO.createCustomer(Customer);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("createCustomer  ERROR :AdminFacade.CLASS",e);
		}
	}
	public void removeCustomer(Customer Customer) throws CouponSystemException{
		CustomerDBDAO CustomerDBDAO=new CustomerDBDAO();
		try {
			CustomerDBDAO.removeCustomer(Customer);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("removeCustomer  ERROR :AdminFacade.CLASS",e);
		}
	}
	public void updateCustomer(Customer Customer) throws CouponSystemException{
		CustomerDBDAO CustomerDBDAO=new CustomerDBDAO();
		try {
			CustomerDBDAO.updateCustomer(Customer);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("updateCustomer  ERROR :AdminFacade.CLASS",e);
		}
	}
	public Customer getCustomer(int id) throws CouponSystemException{
		CustomerDBDAO CustomerDBDAO=new CustomerDBDAO();
		Customer CustById=null;
		try {
			CustById=CustomerDBDAO.getCustomer(id);
		} catch (CouponSystemException e) {
			throw new CouponSystemException("getCustomer  ERROR :AdminFacade.CLASS",e);
		}
		return CustById;
	}
	public Collection<Customer> getAllCustomer() throws CouponSystemException{
		Collection<Customer> CustomerList = null;
		CustomerDBDAO CustomerDBDAO=new CustomerDBDAO();
		try {
			CustomerList=CustomerDBDAO.getAllCustomer();
		} catch (CouponSystemException e) {
			throw new CouponSystemException("getAllCustomer  ERROR :AdminFacade.CLASS",e);
		}
		return CustomerList;
	}
	@Override
	public String toString() {
		return "AdminFacade []";
	}
}
