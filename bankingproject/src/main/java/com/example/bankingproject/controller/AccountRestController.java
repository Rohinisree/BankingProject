package com.example.bankingproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankingproject.entity.Account;
import com.example.bankingproject.service.AccountService;


@RestController
@RequestMapping("api/accounts")
public class AccountRestController {
    
	@Autowired
	private AccountService service;
	
	//CREATE
	@PostMapping
	public Account createAccount(@RequestBody Account account) {
		return service.createAccount(account);
		
	}
	
	//READALL
	@GetMapping
	public List<Account> getAllAccounts() {
		return service.getAllAccounts();
		
	}
	
	//READONE
	@GetMapping("/{id}")
	public Account getAccountById(@PathVariable Long id) {
		return service.getAccountById(id);
		
	}
	
	//UPDATE
	@PutMapping("/{id}")
	public Account updateAccount(@PathVariable Long id,@RequestBody Account account) {
		return service.updateAccount(id,account);
		
	}
	
	//DELETE
	@DeleteMapping("/{id}")
	public String deleteAccount(@PathVariable Long id) {
		service.deleteAccount(id);
		
		return "Account deleted successfully";
		
	}
	
}
