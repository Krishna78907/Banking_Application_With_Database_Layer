package com.practic.danke;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class banku {
	
	@Id
	private String accountHolderName;
	private String account_no;
	private String pin;
	private double balance;
	public banku() {
	}
	public banku(String accountHolderName, String account_no, String pin, double balance) {
		this.accountHolderName = accountHolderName;
		this.account_no = account_no;
		this.pin = pin;
		this.balance = balance;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public boolean setAccountHolderName(String accountHolderName) {
		if(accountHolderName!=null && accountHolderName.matches("^[A-Z][a-z]*( [A-Z][a-z]*)*$")) {
		this.accountHolderName = accountHolderName;
		return true;
		}
		else {
			this.accountHolderName="Invalid";
			return false;
		}
	}
	public String getAccount_no() {
		return account_no;
	}
	public boolean setAccount_no(String account_no) {
		if(account_no!=null && account_no.matches("^\\d+$")) {
			this.account_no = account_no;
			return true;
			}
			else {
				System.out.println("Invalid try again");
				this.account_no="Invalid!";
				return false;
			}
	}
	public String getPin() {
		return pin;
	}
	public boolean setPin(String pin) {
		if(pin!=null && pin.length()==4 && pin.matches("^\\d+$")) {
			this.pin=pin;
			return true;
		}
		else {
			System.out.println("Invalid!");
			this.pin="Invalid!";
			return false;
		}
	}
	public double getBalance() {
		return balance;
	}
	public boolean setBalance(double balance) {
		if(balance>0) {
		this.balance = balance;
		return true;
	}
		else {
			System.out.println("Balance should not be negative");
			this.balance=00000;//Error
			return false;
		}
	}
}
