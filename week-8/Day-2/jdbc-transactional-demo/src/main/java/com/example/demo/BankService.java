package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

	@Autowired
	private AccountDao accountDao;
	
	@Transactional(noRollbackFor=ArithmeticException.class)
	public void transferMoney(int fromId,int toId,double amount) {
		System.out.println("Withdrawing money...");
		accountDao.withdraw(fromId, amount);
		
		if(true) {
			throw new ArithmeticException();
		}
		System.out.println("Depositing Money...");
		accountDao.deposit(toId, amount);
		
		System.out.println("Transfer completed!");
	}
}
