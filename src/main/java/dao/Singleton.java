package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Singleton {
	private static Connection con;
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver O.K");
			con = DriverManager.getConnection("jdbc:mysql://localhost/stockdb","root","");
			System.out.println("connexion successful");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static Connection getCon() {
		return con;
	}
	public static void setCon(Connection con) {
		Singleton.con = con;
	}
}
