package com.Security;

public class AccountInfo {
	private int balance;
	public AccountInfo(int n) {
		balance=n;
	}
	
	public boolean validBalance(int amount) {
		if(balance>=amount) {
			return true;
		}
		return false;
	}
	
	public void updateBalance(int n) {
		balance-=n;
	}
	
	public void showBalance() {
		System.out.println(balance);
	}
}
