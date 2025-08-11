package com.tbf;

//This is a class that models the deposits that TBF's clients can own
public class Deposit extends Asset{
	
	private double apr;
	private double totalBalance;
	
	public Deposit(String code, String type, String label, double apr) {
		super(code, type, label);
		this.apr = apr;
	}
	
	public Deposit(Deposit d, double totalBalance) {
		super(d.getCode(), d.getType(), d.getLabel());
		apr = d.apr;
		this.totalBalance = totalBalance;
	}
	
	public void setTotalBalance(Double balance) {
		this.totalBalance = balance;
	}

	public double getApr() {
		return apr;
	}
	
	public double getBalance() {
		return totalBalance;
	}
	
	public double getRateOfReturn() {
		double apy = Math.exp(apr) - 1;
		return apy;
	}
	
	public double getReturn() {
		double annualReturn = getRateOfReturn() * totalBalance;
		return annualReturn;
	}
	
}
