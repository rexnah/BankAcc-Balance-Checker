package bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class balancechecker {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Account Number: ");
		int accno = sc.nextInt();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");
			String sql = "SELECT holder_name, balance FROM acc WHERE acc_no =?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, accno);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				String name = rs.getString("holder_name");
				double balance = rs.getDouble("balance");
				
				System.out.println("Account Holder: "+ name);
				System.out.println("Balance: $"+balance);}
			else {
				System.out.println("Account not found!");
						
			}
			con.close();
			sc.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
