package com.app.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.app.model.Account;
@Repository
public class HomeRepository implements HomeRepositoryI
{
	List<Account> li=new ArrayList<>();
	
	@Override
	public void addAccount(Account a) {
		li.add(a);
		System.out.println(li);
	}
	
	public List<Account> getList(){
		return li;	
	}
}
