package com.OneRivet.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.OneRivet.Model.Entity.Account;

public class AccountRepository implements RepositoryInterface<Account, String> {

    private Map<String, Account> accountsByUserId = new HashMap<>();

    @Override
    public Optional<Account> findById(String userId) {
        return Optional.ofNullable(accountsByUserId.get(userId));
    }

    @Override
    public List<Account> findAll() {
        return new ArrayList<>(accountsByUserId.values());
    }

    @Override
    public Account save(Account account) {

        if (accountsByUserId.containsKey(account.getUserId())) {
            throw new RuntimeException("Account already exists for user");
        }

        accountsByUserId.put(account.getUserId(), account);
        return account;
    }

    @Override
    public boolean delete(String userId) {

 
        if (!accountsByUserId.containsKey(userId)) {
            return false;
        }

        accountsByUserId.remove(userId);
        return true;
    }

	public boolean update(String id, long accountNumber) {
		Optional<Account> accountOptional = findById(id);
		accountOptional.get().setAccountNumber(accountNumber);
		return true;
	}
}
