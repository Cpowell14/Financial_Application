package com.tbf;

//This is a class that models a stock that TBF's clients can own
public class Stock extends Asset {

	private double quarterlyDividend;
	private double rateOfReturn;
	private double betaMeasure;
	private String symbol;
	private double sharePrice;
	private double numOfShares;

	public Stock(String code, String type, String label, double quarterDividend, double baseRateOfReturn, double betaMeasure,
			String symbol, double sharePrice) {
		super(code, type, label);
		this.quarterlyDividend = quarterDividend;
		this.rateOfReturn = baseRateOfReturn;
		this.betaMeasure = betaMeasure;
		this.symbol = symbol;
		this.sharePrice = sharePrice;
	}
	
	public Stock(Stock s, double numOfShares) {
		super(s.getCode(), s.getType(), s.getLabel());
		quarterlyDividend = s.quarterlyDividend;
		rateOfReturn = s.rateOfReturn;
		betaMeasure = s.betaMeasure;
		symbol = s.symbol;
		sharePrice = s.sharePrice;
		this.numOfShares = numOfShares;
	}

	
	public double getQuarterDiv() {
		return quarterlyDividend;
	}

	public double getBaseRateOfReturn() {
		return rateOfReturn;
	}

	public double getBetaMeasure() {
		return betaMeasure;
	}

	public String getSymbol() {
		return symbol;
	}

	public double getSharePrice() {
		return sharePrice;
	}
	
	public double getNumShares() {
		return numOfShares;
	}
	
	public double getAnnualReturn() {
		double annualDividend = quarterlyDividend * 4;
		double annualReturn = ((rateOfReturn) * sharePrice * numOfShares) + (annualDividend * numOfShares);
		return annualReturn;
	}
	
	public double getRateOfReturn() {
		double annualReturn = ((rateOfReturn) * sharePrice * numOfShares) + (quarterlyDividend * 4 * numOfShares);
		double rateOfReturn = annualReturn / (sharePrice * numOfShares);
		return rateOfReturn;
	}

}
