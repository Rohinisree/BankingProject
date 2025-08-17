package com.example.bankingproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bankingproject.entity.Account;
import com.example.bankingproject.repository.AccountRepository;


@Service
public class AccountService {
    
	@Autowired
	private AccountRepository repo;
	
	public List<Account> getAllAccounts(){
		
		return repo.findAll();
		
	}
	
	public Account getAccountById(Long id) {
		return repo.findById(id).orElse(null);
		
	}
	public Account createAccount(Account account) {
		return repo.save(account);
		
	}
	
	public Account updateAccount(Long id,Account accountDetails) {
		Account account = repo.findById(id).orElseThrow(()-> new RuntimeException("Account details not found"));
		account.setAccountNumber(accountDetails.getAccountNumber());
		account.setAccountType(accountDetails.getAccountType());
		account.setBalance(accountDetails.getBalance());
		return repo.save(account);
		
	}
	public void deleteAccount(Long id) {
		repo.deleteById(id);
	}
}
