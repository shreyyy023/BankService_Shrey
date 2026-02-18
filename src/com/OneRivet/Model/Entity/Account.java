package com.OneRivet.Model.Entity;

public class Account {
private String userId;
	
	private Long accountNumber;
	
	private double accountBalance;

	
	
	public Account(String userId, long accountNumber, double accountBalance) {
		super();
		this.userId = userId;
		this.accountNumber = accountNumber;
		this.accountBalance = accountBalance;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}
	@Override
	public String toString() {
	    return "Account{" +
	            "userId='" + userId + '\'' +
	            ", accountNumber=" + accountNumber +
	            ", accountBalance=" + accountBalance +
	            '}';
	}

}
