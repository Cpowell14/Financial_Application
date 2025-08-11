package com.tbf;

//This is a class that models the investments TBF's clients can own
public class Investment extends Asset {

	private double quarterlyDividend;
	private double rateOfReturn;
	private double omega;
	private double totalValue;
	private double percentOwned;

	public Investment(String code, String type, String label, double quarterDiv, double baseRateOfReturn,
			double baseOmega, double totalValue) {
		super(code, type, label);
		this.quarterlyDividend = quarterDiv;
		this.rateOfReturn = baseRateOfReturn;
		this.omega = baseOmega;
		this.totalValue = totalValue;
	}
	
	public Investment(Investment i, double percentOwned) {
		super(i.getCode(), i.getType(), i.getLabel());
		quarterlyDividend = i.quarterlyDividend;
		rateOfReturn = i.rateOfReturn;
		omega = i.omega;
		totalValue = i.totalValue;
		this.percentOwned = percentOwned;
	}
	
	public void setPercentOwned(Double percent) {
		this.percentOwned = percent;
	}

	public double getQuarterDiv() {
		return quarterlyDividend;
	}

	public double getBaseRateOfReturn() {
		return rateOfReturn;
	}

	public double getBaseOmega() {
		return omega;
	}

	public double getTotalValue() {
		return totalValue;
	}

	public double getPercentOwned() {
		return percentOwned;
	}
	
	public double getOmegaMeasure() {
		double eToPower = Math.exp(-125500/totalValue);
		double w = omega + eToPower;
		return w;
	}
	
	public double getExpectedReturn() {
		double amount = ((rateOfReturn) * (totalValue)) + (4 * quarterlyDividend);
		return amount * (percentOwned);
	}
	
	public double getExpectedRate() {
		double amount = ((rateOfReturn) * (totalValue)) + (4 * quarterlyDividend);
		amount *= (percentOwned);
		double rate = (amount * 10000 / (totalValue * (percentOwned)));
		return rate;
	}

}
