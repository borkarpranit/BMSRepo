package com.app.repository;

import java.util.List;

import com.app.model.Account;

public interface HomeRepositoryI {
public void addAccount(Account a);
public List<Account> getList();

}
