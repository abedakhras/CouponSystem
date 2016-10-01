import java.lang.reflect.Array;

import dbdao.CompanyDBDAO;
import facade.AdminFacade;
import facade.CouponClientFacade;
import Beans.Company;
import Beans.Customer;
import CouponSystem.CouponSystem;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class AdminFacadeTester {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// logIn to system as a administrator
		System.out.println("welcome to adminFacade Tester");
		CouponClientFacade adminClient = null;
		try {
			adminClient = CouponSystem.getInstace().login("admin", "1234",	ClientType.admin);
			System.out.println("#################");
			System.out.println("LOGIN METHOD WHITH USER=admin AND PASS=1234:");
			System.out.println("expected result client type =  AdminFacade []      :"+ "     result   " + adminClient.toString());
			System.out.println("\n");
			CompanyDBDAO temp = new CompanyDBDAO();// create companyDBDAO
			AdminFacade AdminFacade = (AdminFacade) adminClient;
			CouponSystem.getInstace().Shutdown();
			/*
			 * create company method
			 */
			// System.out.println("CREATE COMPANY METHOD ");
			// System.out
			// .println("NEW COMPANY =  USER: Aroma Espresso Bar     PASS:Aroma123454     EMAIL:aroma@contact.com");
			// Company company = new Company("Alvarion", "Alvarion123454",
			// "Alvarion@contact.com");
			// HANDLLER
			// AdminFacade.addCompany(company);
			// System.out.println("the company has been added");

			/*
			 * remove method the same object that added we remove it again
			 */
			// company=temp.getCompany(company.getComp_Name()); // GET THE ID
			// THAT CREATED BY THE SQL TABLE
			// AdminFacade.removeCompany(company);// REMOVE THE COMANY
			// System.out.println("the company has been delleted");

			/*
			 * update company details
			 */
			// System.out.println("\n");
			// System.out.println("update comapny method");
			// System.out.println("change aroma@contact.com TO abed16021994@gmail.com");
			// company=temp.getCompany(company.getComp_Name());
			// company.setEmail("abed16021994@gmail.com");
			// AdminFacade.updateCompany(company);
			// System.out.println("COMPANY HAS BEEN UPDATED");

			/*
			 * get company by id
			 */

//			 System.out.println("\n");
//			 System.out.println("GET THE COMPANY BY ID ");
//			 System.out.print("THE RESULT : ");
//			 System.out.println(AdminFacade.getCompany(316));

			/*
			 * getAllCompanies
			 */
			// System.out.println("\n");
			// System.out.println("GET ALL COMPANIES :");
			// System.out.println(AdminFacade.getAllCompanies().toString());

			/*
			 * CUSTOMER METHODS
			 */

			/*
			 * CREATE CUSTOMERS :
			 */
			// System.out.println("CREATE CUSTOMER MEHOD :");
			// Customer newCustomer= new Customer("MECHAL", "MECHAL123454");
			// AdminFacade.createCustomer(newCustomer);
			// System.out.println("the customer has been added ");

			/*
			 * REMOVE CUSTOMER
			 */
			// Customer exiteCustomer = new Customer("abed", "abed123454");
			// exiteCustomer.setID(128);
			// AdminFacade.removeCustomer(exiteCustomer);
			// System.out.println("the Customer has been deleted");
			/*
			 * UPDATE CUSTOMER
			 */
			// System.out.println("update customer : ");
			// Customer exiteCustomer = new Customer("aldar", "aldar123454");
			// exiteCustomer.setID(228);
			// AdminFacade.updateCustomer(exiteCustomer);
			// System.out.println("the customer detail has been updated");
			/*
			 * getCustomerById
			 */
			// System.out.println("GET CUSTOMER BY ID:");
			// System.out.println(AdminFacade.getCustomer(228));
			/*
			 * GET ALL CUSTOMERS :
			 */
			// System.out.println("GET ALL CUSTOMERS METHOD:");
			// System.out.println("CUSTOMERS LIST :");
			// System.out.println(AdminFacade.getAllCustomer().toString());

		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
