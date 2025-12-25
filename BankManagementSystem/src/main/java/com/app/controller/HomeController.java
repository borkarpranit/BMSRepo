package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.model.Account;
import com.app.service.HomeServiceI;

@Controller
public class HomeController {
	@Autowired
	HomeServiceI hs;
	
	@RequestMapping("/")
	public String preLogin()
	{
		return "login";
	}
	
	@RequestMapping("/home")
	public String login(@RequestParam("username")String username,@RequestParam("password")String password)
	{  
		if(username.equals("admin")&&password.equals("admin"))
		{
			return "home";
		}
		else
		{
			return "login";
		}
	}
	
	@RequestMapping("/acc")
	public String preAccount()
	{
		return "account";
	}
	
	@RequestMapping("/delacc")
	public String delAccount()
	{
		return "deleteacc";
	}
	
	@RequestMapping("/depo")
	public String preDeposit()
	{
		return "deposit";
	}
	
	@RequestMapping("/with")
	public String prewithdraw()
	{
		return "withdraw";
	}
	
	@RequestMapping("/chek")
	public String preBalance()
	{
		return "balance";
	}
	
	@RequestMapping("/returnHome")
	public String rsuccess()
	{
		return "home";
	}
	
	@RequestMapping("/logout")
	public String hLogOut()
	{
		return "login";
	}
	
	@RequestMapping("/back")
	public String aBack()
	{
		return "home";
	}
	
	
	@RequestMapping("/created")
	public String createAccount( @ModelAttribute Account a,ModelMap m)
	{
		hs.addAccount(a);
		m.put("msg", "Create account");
		m.put("data" ,"Successfully");
		return "success";
	}
	
	@RequestMapping("/deleted")
	public String delete(@RequestParam("account_no") long account_no,ModelMap m)
	{
		Account ac = hs.deleteAccount(account_no);
		if(ac==null)
		{
			m.put("msg", "Account Delete");
			m.put("data", "Account not found");
		}
		else
		{
			m.put("msg", "Account Delete");
			m.put("data", "Successfully");
		}
		return "success";	
	}
	
	@RequestMapping("/deposited")
	public String deposit(@RequestParam("acc") long acc,@RequestParam("amount") int amount,ModelMap m)
	{  
	long balance=  hs.depositbalance(acc, amount);
	if(balance==-1)
	{
	m.put("msg","Deposit Page" );
	m.put("data","Account not found");
	}
	else
	{
		m.put("msg","Deposit successfully" );
		m.put("data",balance);
	}
		return "success";
	}
	
	@RequestMapping("/withdraw")
	public String withdraw(@RequestParam("acc")long acc,@RequestParam("amount")int amount,ModelMap mm)
	{	
		long balance=hs.withdrawBalance(acc, amount);
		if(balance==-2)
		{
			mm.put("msg","Withdraw amount");
			mm.put("data", "Account not found");
		}else if(balance==-1)
		{
			mm.put("msg", "Withdraw amount");
			mm.put("data", "Insufficient Funds..!");
		}else
		{
			mm.put("msg", "Withdraw amount");
			mm.put("data", "Your remaining balance"+balance);
		}
		return "success";
	}
	
	@RequestMapping("/check")
	public String checkBalance(@RequestParam("acc")long acc,ModelMap mm)
	{
		long balance=hs.checkBalance(acc);
		if(balance==-1)
		{
			mm.put("msg", "Balance page");
			mm.put("data", "Account Not Found");
		}
		else
		{
			mm.put("msg", "Balance page");
			mm.put("data", balance);
		}
		return "success";
	}
	
//	@RequestMapping("/trans")
//	public String pretransfer()
//	{
//		return "transfer";	
//	}
//	
//	@RequestMapping("/transforamount")
//	public String transfer(@RequestParam("from")long from,@RequestParam("too")long too,@RequestParam("amount")long amount)
//	{	
//		hs.transferFund();
//		return "success";
//	}
}
