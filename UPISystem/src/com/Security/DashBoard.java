package com.Security;

import java.io.IOException;
import java.util.*;
public class DashBoard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.println("Welcome to Easy UPI Transaction");
		HashMap<String,String> hm = new HashMap<>();
		hm.put("garvit","12345");
		AccountInfo obj = new AccountInfo(20000);
		while(true) {
			System.out.println("Sign Up:\n 1) New User \n 2) Login");
			try {
				int n = input.nextInt();
				if(n==1 || n==2) {
					break;
				}
				else {
					throw new IOException();
				}
			}
			catch(Exception E) {
				System.out.println("Enter a valid input");
				input.nextLine();
			}
		}
		while(true) {
			System.out.println("UserName: ");
			String unsername = input.next();
			System.out.println("Password: ");
			String password = input.next();
			try {
				if(hm.containsKey(unsername) && hm.get(unsername).equals(password)) {
					break;
				}
				else {
					throw new IOException();
				}
			}
			catch(Exception E) {
				System.out.println("Invalid Credentials");
				
			}
		}
		System.out.println("Enter type of transaction: ");
		System.out.println("1) Credit Card \n2) UPI \n3) Wallet \n4) NetBanking");
		int type = input.nextInt();
		System.out.println("Enter the beneficiary username: ");
		String username_bene = input.next();
		while(true) {
			System.out.println("Enter Amount: ");
			int amount = input.nextInt();
			if(!obj.validBalance(amount)) {
				System.out.println("Balance too Low");
				continue;
			}
			if(type==1) {
				CreditCard obj2 = new CreditCard();
				if(obj2.transaction(obj, amount)) {
					System.out.println("Balance updated");
					obj.showBalance();
					break;
				}
				else {
					System.out.println("Transaction Failed");
				}
			}
			else if(type==2) {
				UPI obj2 = new UPI();
				if(obj2.transaction(obj, amount)) {
					System.out.println("Balance updated");
					obj.showBalance();
					break;
				}
				else {
					System.out.println("Transaction Failed");
				}
				
			}
		}
		
	}

}
