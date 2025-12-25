package com.app.service;

import com.app.model.Account;

public interface HomeServiceI {
public void addAccount(Account a);
public long depositbalance(long acc,int amount);
public long withdrawBalance(long acc,int amount);
public long checkBalance(long acc);
public long transferFund(long from,long too,long amount);
public Account deleteAccount(long acc);
}
