package com.OneRivet.Service;

import java.util.List;
import java.util.Optional;

import com.OneRivet.Exceptions.AccountNotFoundException;
import com.OneRivet.Exceptions.UserNotFoundExeption;
import com.OneRivet.Model.Entity.Account;
import com.OneRivet.Model.Entity.User;
import com.OneRivet.Repository.AccountRepository;
import com.OneRivet.Repository.UserRepository;

public class BankService {

	UserRepository userRepository= new UserRepository();
	AccountRepository accountRepository = new AccountRepository();
	
	
	public String createUser(String userId,String userName,String userEmail) {
		if(userId=="" || userName=="" || userEmail=="") {
			throw new RuntimeException("There should be no value left empty");
		}
		User user = new User(userId,userName,userEmail);
		userRepository.save(user);
		return "user created succesfully with name: "+user.getUserName()+" and email: "+user.getEmail();
	}
	
	
	public User findUserById(String userId) throws UserNotFoundExeption {

		Optional<User> userOptional =(userRepository.findById(userId));
		if(userOptional.isEmpty()) {
			throw new UserNotFoundExeption("User not found with id: "+userId);
		}else {
			return userOptional.get();
		}
	}
	
	
	
	
	

	public boolean deleteUser(String id) throws UserNotFoundExeption, AccountNotFoundException {
		Optional<User> userOptional =(userRepository.findById(id));
		if(userOptional.isEmpty()) {
			throw new UserNotFoundExeption("User not found with id: "+id);
		}else {
			accountRepository.delete(id);

			return userRepository.delete(id);
		}
		

	}
	
	public List<User> findAllUsers(){
		return userRepository.findAll();
	}
	
	public boolean updateUser(String userId,String userEmail,String userName) throws UserNotFoundExeption {
		Optional<User> userOptional = userRepository.findById(userId);
		if(userOptional.isEmpty()) {
			throw new UserNotFoundExeption("User not found with id: "+userId);
		}
		User user = userOptional.get();
		
		return userRepository.update(userId, userEmail,userName);
		
		
	}
	

	
	//--------------------------------------------------------------------------------------------------------------------------------
	
	public Account createAccount(String userId,long accountNumber,double accountBalance) throws UserNotFoundExeption {
		if(userId=="" || accountNumber == 0 || accountBalance==0.0) {
			throw new RuntimeException("There should be no value left empty");
		}
		Account account = new Account(userId, accountNumber, accountBalance);
		
		Optional<User> userOptional = userRepository.findById(userId);
		if(userOptional.isEmpty()) {
			throw new UserNotFoundExeption("User not found with id: "+userId);
		}
		User user = userOptional.get();
		System.out.println(account.toString());
		user.setUserAccount(account);
		return accountRepository.save(account);
	}
	
	public Account findAccountById(String id) throws AccountNotFoundException {
		Optional<Account> accountOptional = accountRepository.findById(id);
		if(accountOptional.isEmpty()) {
			
			throw new AccountNotFoundException("Account not found with id: "+id);
		}
		Account account = accountOptional.get();
		
		return account;
	}


	public void deleteAccount(String id) throws AccountNotFoundException {
		Account account = accountRepository
	            .findById(id)
	            .orElseThrow(() ->
	                    new AccountNotFoundException("Account not found with id: " + id)
	            );

	    accountRepository.delete(id);

	    System.out.println("Account deleted successfully with id: " + id);		
	}
	
	public List<Account> findAllAccounts() {
		return accountRepository.findAll();
	}
	
	public double checkBalance(String userId) {
	    Account account = accountRepository.findById(userId)
	        .orElseThrow(() -> new RuntimeException("Account not found"));
	    return account.getAccountBalance();
	}
	
	
	public boolean updateAccount(String id,long accountNumber) throws AccountNotFoundException {
		Optional<Account> accountOptional = accountRepository.findById(id);
		if(accountOptional.isEmpty()) {
			throw new AccountNotFoundException("Account not found with id: "+id);
		}
		return accountRepository.update(id,accountNumber);
	
	}
	
	

	public void deposit(String userId, double amount) {

	    if (amount <= 0) {
	        throw new IllegalArgumentException("Deposit must be positive");
	    }
	    if (amount > 10_000_000) {
	        throw new IllegalArgumentException("Amount exceeds transaction limit");
	    }


	    Account account = accountRepository.findById(userId)
	        .orElseThrow(() -> new RuntimeException("Account not found"));

	    account.setAccountBalance(account.getAccountBalance() + amount);
	}

	public void withdraw(String userId, double amount) {

	    if (amount <= 0) {
	        throw new IllegalArgumentException("Withdrawal must be positive");
	    }

	    Account account = accountRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("Account not found"));

	    if (account.getAccountBalance() < amount) {
	        throw new IllegalStateException("Insufficient balance");
	    }

	    account.setAccountBalance(account.getAccountBalance() - amount);
	}


	public boolean login(String userId) {
		Optional<User> userOptional = userRepository.findById(userId);
		if(userOptional.isEmpty()) {
			return false;
		}
		else {
			return true;
		}
	}


	

	
}
