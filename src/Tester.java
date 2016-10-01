import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Locale;

import org.apache.derby.tools.sysinfo;
import org.omg.PortableInterceptor.ORBInitInfoPackage.DuplicateName;

import Beans.Company;
import Beans.Coupon;
import Beans.Customer;
import CouponSystem.CouponSystem;
import CouponsExceptipn.CouponSystemException;
import DialyCouponExpirationTask.DialyCouponExpirationTask;
import Enums.CouponType;
import daoInterfaces.CompanyDAO;

import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;

import db.ConnectionPool;
import dbdao.CompanyDBDAO;
import dbdao.CouponDBDAO;
import dbdao.CustomerDBDAO;
import facade.AdminFacade;
import facade.CompanyFacade;
import facade.CouponClientFacade;
import facade.CustomerFacade;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Tester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Connection con = ConnectionPool.getInstance().getConnection();
		// System.out.println(con);
		try {
			// String
			// sql="create table Coupon(ID INTEGER NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1) , TITLE VARCHAR(255) , START_DATE VARCHAR(255) ,END_DATE VARCHAR(255) , AMOUNT INTEGER , TYPE VARCHAR(255), MESSAGE VARCHAR(500) ,PRICE DOUBLE , IMAGE VARCHAR(500) )";
			// String sql1="drop table Customer";
			// Statement stmt=con.createStatement();
			// stmt.executeUpdate(sql);
			// CustomerDBDAO dba = new CustomerDBDAO();
			// Customer Customer = new Beans.Customer("javaAll",
			// "javaALL753951");
			// Customer.setID(8);
			// Customer cust=dba.getCustomer(1);
			// System.out.println(cust);
			// System.out.println(dba.login("abed", "abed1234554"));
			// // ArrayList<Customer> cust=dba.getAllCustomer();
			// System.out.println(cust.toString());
			// // String
			// sql="create table Coupon(ID INTEGER NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1) , TITLE VARCHAR(255) , START_DATE VARCHAR(255) ,END_DATE VARCHAR(255) , AMOUNT INTEGER , TYPE VARCHAR(255), MESSAGE VARCHAR(500) ,PRICE DOUBLE , IMAGE VARCHAR(500),unique(TITLE) )";
			// String sql1="drop table Customer";
			// Statement stmt=con.createStatement();
			// stmt.executeUpdate(sql);
			// Company COM = new
			// Company("ABED","PANETC12345","abed16021994@gmail.com");
			// CompanyDBDAO db =new CompanyDBDAO();
			// System.out.println(db.login("KFC", "KFC12345"));
			// db.removeCompany(COM);
			/***************************
			 *** Tester for coupon **
			 **************************/
			// SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			// java.util.Date StartDate = formatter.parse( "11/07/2010");
			// java.util.Date endDate = formatter.parse("20/08/2016");

			// try {
			//
			// java.util.Date Date = formatter.parse(dateInString);
			// System.out.println(formatter.format(Date));
			//
			// } catch (ParseException e) {
			// e.printStackTrace();
			// }
			// Coupon newCoupon =new Coupon("UPDATE" , StartDate, endDate, 45 ,
			// CouponType.VEGTABELS , "THE NEW MASSEGE IS UPDATED" , 30000.00 ,
			// "C://IMAGES/ALLA/ASDASD/BB.JPG");
			// System.out.println(formatter.format(StartDate));
			// newCoupon.setID(6);
			// System.out.println(newCoupon.getSTART_DATE().toString());
			// System.out.println(TYPE.FOOD.toString());
			// CouponDBDAO db = new CouponDBDAO();
			// db.createCoupon(newCoupon);
			// newCoupon.setID(7);
			// System.out.println(db.getCouponByType(newCoupon));
			// db.updateCoupon(newCoupon);
			// db.removeCoupon(newCoupon);
			// System.out.println(newCoupon);
			/**************************
			 ** coustomer_coupon **
			 **************************/
			// String createJionTable =
			// "create table company_coupon(comp_id numeric , coupon_id numeric , primary key( comp_id , coupon_id))";
			// Statement stmt=con.createStatement();
			// stmt.executeUpdate(createJionTable);
			/*************************
			 * COMPANY TALBE **
			 *************************/
			// String
			// sql="create  table  customer(ID INTEGER NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1) , CUST_NAME varchar(255) , PASSWORD varchar(255) ,UNIQUE(CUST_NAME) )";
//			 String sql="create table Coupon(ID INTEGER NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1) , TITLE VARCHAR(255) , START_DATE VARCHAR(255) ,END_DATE VARCHAR(255) , AMOUNT INTEGER , TYPE VARCHAR(255), MESSAGE VARCHAR(500) ,PRICE DOUBLE , IMAGE VARCHAR(500),UNIQUE(TITLE) )";
//			 String sqldeletetable = "drop table Coupon";
//			 Statement stmt=con.createStatement();
//			 stmt.executeUpdate(sql);
//			Adminfacade cdb = new Adminfacade();
//			Company company = new Company("ashrf sport", "abed123454",
//					"abed16021994");
//			Customer customer = new Customer("monika", "abed12354");
//			try {
//				cdb.createCustomer(customer);
//			} catch (Exception e) {
//				// TODO: handle exception
//				e.printStackTrace();
//			}
//			 CompanyFacade COMFACADDE = new CompanyFacade();
//			 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
//			 java.util.Date StartDate = formatter.parse( "29/03/2010");
//			 java.util.Date endDate = formatter.parse("05/04/2016");
//			 Coupon coupon = new Coupon("41kids", StartDate, endDate, 50,CouponType.VEGTABELS, "5% descount", 300.00, "c://asdasd/asdasdasds");
//			 COMFACADDE.createCoupon(coupon);
//			 CouponClientFacade Cleint= CouponSystem.getInstace().login("admin", "1234", "admin");
//			 Coupon coupon=new Coupon("Babylon coupon7", StartDate, endDate, 12,CouponType.CLEAN, "  Free cars", 450.00, "c://asdasd/asdasd/image.jpg");
//			 Customer newCustomer = new Customer("abed", "abed123454");
//			 CouponClientFacade Cleint= CouponSystem.getInstace().login("admin", "1234", "admin");
//			 if(Cleint instanceof AdminFacade){
//				 AdminFacade adminClient =(AdminFacade) Cleint;
//				System.out.println( adminClient.getAllCustomer());
//			 }
//			 if(Cleint instanceof CompanyFacade){
//				 System.out.println(Cleint);
//				 CompanyFacade companyClient = (CompanyFacade)Cleint;
//				 companyClient.createCoupon(coupon);
//				 companyClient.removeCoupon(coupon);
//				 System.out.println(companyClient.getCouponByType(coupon));
//				System.out.println( companyClient.getCouponByType(coupon));
//			 }
//			 if(Cleint instanceof CustomerFacade){
//				 CustomerFacade CustomerClient= (CustomerFacade)Cleint;
//				 CustomerClient.purchaseCoupon(coupon);
//				 coupon.setID(128);
//				 System.out.println(CustomerClient.getAllPurshaseCouponsByType(coupon));
//				 System.out.println(CustomerClient.getAllPurshaseCouponsByPrice(450.00));
//			 }
//			 DialyCouponExpirationTask thread1 = new DialyCouponExpirationTask();
//			 thread1.StopTask();
			 
//			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//			System.out.println(dateFormat.format(Calendar.getInstance().getTime()));
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
