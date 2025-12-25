package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Account;
import com.app.repository.HomeRepositoryI;
@Service
public class HomeService implements HomeServiceI {
	@Autowired
HomeRepositoryI rs;
	@Override
	public void addAccount(Account a) {
		rs.addAccount(a);
		
	}
	@Override
	public long depositbalance(long acc, int amount) {
		long balance=0;
		List<Account> li=rs.getList();
		for(Account al:li) {
			if(al.getAccount_no()==acc) {
				
			al.setBalance(al.getBalance()+amount);	
			balance=al.getBalance();
			return balance;	
			}
		}
		return -1;
	}
	
	
	@Override
	public long withdrawBalance(long acc, int amount) {
		List<Account> li=rs.getList();
		long balance=-2;
		for(Account ac:li)
		{
			if(ac.getAccount_no()==acc)
			{
				if(amount > ac.getBalance())
				{
					return -1;
				}
				else
				{
					ac.setBalance(ac.getBalance()-amount);
					balance=ac.getBalance();
					return balance;
				}
			}
		}
		return balance;
		
	}
	
	
	@Override
	public long checkBalance(long acc) {
		
		List<Account> ac=rs.getList();
		for(Account i:ac) {
			if(i.getAccount_no()==acc)
			{		
				return  i.getBalance();
			}
		}
		return -1;
	}
	
	
	@Override
	public long transferFund(long from, long too, long amount) {
		List<Account> a = rs.getList();
		
		for(Account a1:a)
		{
			if(a1.getAccount_no()==from)
			{
				a1.setBalance(a1.getBalance()-amount);
				long balance = a1.getBalance();
			} 
					
		}
		
		for(Account a2:a)
		{
			if(a2.getAccount_no()==too)
			{
				a2.setBalance(a2.getBalance()+amount);
				long balance = a2.getBalance();
			}
		}
		
		return 0;
	}
	@Override
	public Account deleteAccount(long acc) {
		List<Account> ac = rs.getList();
		Account al=null;
		for(Account a:ac)
		{
			if(a.getAccount_no()==acc)
			{
				al=a;
			}
		}
		if(al!=null)
		{
			ac.remove(al);
			System.out.println(ac);
		}
		return al;
		
	}
}
