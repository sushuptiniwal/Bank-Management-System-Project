package com.cjc.bms.app;

import java.util.Scanner;
import com.cjc.bms.serivce.*;
import com.cjc.bms.serviceimpl.*;



public class Application {
 public static void main(String[] args) {
	
			Scanner sc = new Scanner(System.in);
			Rbi r = new Sbi();
			
			while(true)  {
				System.out.println("\n====SBI  BANK=====");
				System.out.println("1.Create Account");
				System.out.println("2.Display Money");
				System.out.println("3.Deposit Money");
				System.out.println("4.Withdraw Money");
				System.out.println("5.balance check");
				System.out.println("6.Exit");
				
				System.out.println("Enter your choice");
				int choice = sc.nextInt();
				
				switch(choice) {
				case 1:
				     r.createAccount();
				     break;
				case 2:
					r.displayAIIDetails();
					break;
				case 3:
					r.depositMoney();
					break;
				case 4:
					r.withdrawal();
					break;
				case 5:
					r.balanceCheck();
					break;
				default:
					System.out.println("Invalid choice");
					
				}
			}
			
			
}

}
