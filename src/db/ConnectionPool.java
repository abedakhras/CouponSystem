package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */


public class ConnectionPool {
	private String serverUrl ="jdbc:derby://localhost:1527/CouponSystemDB";
	private static  ConnectionPool instance =null;
	private final int NUMOFCONS = 10;
	private Set<Connection> ConnectionList= new HashSet<>();
	
	
	private ConnectionPool()  throws SQLException{
		for(int i = 0 ; i <NUMOFCONS ; i++){
			ConnectionList.add(DriverManager.getConnection(serverUrl));
		}
	}
	
	public static  ConnectionPool getInstance() throws SQLException{
		if(instance==null){
			instance =new ConnectionPool();
		}
		return instance;
	}
	public synchronized Connection getConnection() {
		while (ConnectionList.isEmpty()) {
			try {
				this.wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		Iterator <Connection> it = ConnectionList.iterator();
		Connection con = it.next();
		it.remove();
		return con;
	}
	public synchronized void returnConnection(Connection con){
		ConnectionList.add(con);
		notify();
	}
	public synchronized void clossAllConnectios(){
		for(Connection con  : ConnectionList){
			try {				
				con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
}
