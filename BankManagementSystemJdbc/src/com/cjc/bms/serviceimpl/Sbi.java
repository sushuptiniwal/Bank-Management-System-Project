package com.cjc.bms.serviceimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.cjc.bms.config.DbConnection;
import com.cjc.bms.serivce.Rbi;

public class Sbi implements Rbi  {
	Scanner sc = new Scanner(System.in);
	Connection con =DbConnection.getConnection();

	@Override
	public void createAccount() {
System.out.println("--SBI Account Creation");
		
		System.out.println("Enetr the Account number");
		 int accNo = sc.nextInt();
		
		System.out.println("Enter name");
		 String name=sc.next();
		
		System.out.println("Enter Mobile number");
		long mobileNO=sc.nextLong();
		 
		System.out.println("Enter adharNo");
		long adharNo=sc.nextLong();
		
		System.out.println("Enter gender");
		 String gender = sc.next();
		
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		System.out.println("Enetr balance");
		Double balance =sc.nextDouble();
		try {
			String sql="insert into account1 values(?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, accNo);
			ps.setString(2,name);
			ps.setLong(3, mobileNO);
			ps.setLong(4, adharNo);
			ps.setString(5, gender);
			ps.setInt(6, age);
			ps.setDouble(7, balance);
			
			ps.executeUpdate();
			System.out.println("Account created Sucessfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void displayAIIDetails() {
		System.out.println("Enter Account Number to display ");
		int accNo=sc.nextInt();
		try {
			String sql="select * from account1 where accNo=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, accNo);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("------Account details------");
				System.out.println("AccNo:"+rs.getInt("accNo"));
				System.out.println("name:"+rs.getString("name"));
				System.out.println("mobileNo:"+rs.getLong("mobNo"));
				System.out.println("adharNo:"+rs.getLong("adharNo"));
				System.out.println("gender:"+rs.getString("gender"));
				System.out.println("age:"+rs.getInt("age"));
				System.out.println("balance:"+rs.getDouble("balance"));
				
			}else {
				System.out.println("Account not found!");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
			}

	@Override
	public void depositMoney() {
		System.out.println("Enetr account number:");
		int accNo=sc.nextInt();
		System.out.println("Enetr amount to deposit");
		double amount=sc.nextDouble();
		try {
			String sql="update account1 set balance =balance  + ? where accNo=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setDouble(1, amount);
			ps.setInt(2, accNo);
			
			int i=ps.executeUpdate();
			if(i>0) {
				System.out.println("Deposit sucessful!");
			}else {
				System.out.println("Account not found");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void withdrawal() {
		System.out.println("Enter Account Number:");
		int accNo=sc.nextInt();
		
		System.out.println("Enetr amount to withdraw:");
		double amount=sc.nextDouble();
		
		try {
			String checkSql="select balance from account1 where accNo=?";
			PreparedStatement ps1 =con.prepareStatement(checkSql);
			ps1.setInt(1, accNo);
			ResultSet rs=ps1.executeQuery();
			
			if(rs.next()) {
				double balance=rs.getDouble("balance");
				if(balance >=amount) {
					String sql="update account set balance =balance -? where accNo=?";
					PreparedStatement ps2 =con.prepareStatement(sql);
					ps2.setDouble(1, amount);
					ps2.setInt(2, accNo);
					ps2.executeUpdate();
					System.out.println("withdrawl successful!");
				}else {
					System.out.println("Insufficient balance!");
				}
			}else {
				System.out.println("Account not found");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void balanceCheck() {
		System.out.println("Enetr account number");
		int accNo=sc.nextInt();
		try {
			String sql="select balance from account1 where accNo=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, accNo);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("current balance :"+rs.getDouble("balance"));
			}else {
				System.out.println("Account not found!");
			}
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
	}

}
