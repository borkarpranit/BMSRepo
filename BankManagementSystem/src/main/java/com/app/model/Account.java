package com.app.model;

public class Account {
private String name;
private String address;
private long account_no;
private int age;
private long balance;
public long getBalance() {
	return balance;
}
public void setBalance(long balance) {
	this.balance = balance;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public long getAccount_no() {
	return account_no;
}
public void setAccount_no(long account_no) {
	this.account_no = account_no;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
@Override
public String toString() {
	return "Account [name=" + name + ", address=" + address + ", account_no=" + account_no + ", age=" + age
			+ ", balance=" + balance + "]";
}

}
