package com.luaforge.service;

import org.springframework.stereotype.Service;

import com.luaforge.repo.AccountRepo;

@Service
public class AccountService {
	
	private final AccountRepo accountRepo;
	
	public AccountService(AccountRepo accountRepo) {
		// TODO Auto-generated constructor stub
		this.accountRepo = accountRepo;
	}
	
}
