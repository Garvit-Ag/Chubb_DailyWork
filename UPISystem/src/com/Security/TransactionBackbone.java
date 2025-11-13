package com.Security;

public abstract class TransactionBackbone {
	abstract boolean transaction(AccountInfo obj, int amount);
}
