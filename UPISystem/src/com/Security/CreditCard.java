package com.Security;

import java.io.IOException;

public class CreditCard extends TransactionBackbone {
	
	int lower_limit = 100;
	int upper_limit = 100000;
	
	@Override
	boolean transaction(AccountInfo obj, int amount) {
		// TODO Auto-generated method stub
		try {
			if(amount<lower_limit || amount>upper_limit) {
				throw new IOException();
			}
			obj.updateBalance(amount);
			return true;
		}
		catch(Exception e){
			System.out.println("Invalid Amount for UPI");
			return false;
		}
	}

}
