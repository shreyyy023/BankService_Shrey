package com.OneRivet.Model.Entity;



public class User {

	private String userId;
	
	private String userName;
	
	private String email;
	
	private Account userAccount;

	public User(String userId, String userName, String email) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.userAccount = null;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Account getUserAccount() {
		return userAccount;
	}

	public void setUserAccount(Account userAccount) {
		this.userAccount = userAccount;
	}

	@Override
	public String toString() {
	    return "User{" +
	            "userId='" + userId + '\'' +
	            ", userName='" + userName + '\'' +
	            ", email='" + email + '\'' +
	            ", accountNumber=" + 
	                (userAccount != null ? userAccount.getAccountNumber() : "No Account") +
	            '}';
	}

	
	
}
