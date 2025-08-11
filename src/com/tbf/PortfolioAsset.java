package com.tbf;

// Class that creates an object of Assets specifically in a Portfolio
public class PortfolioAsset {

	private String portfolioCode;
	private String assetCode;
	private double totalvalue;
	
	public PortfolioAsset(String portfolioCode, String assetCode, double totalValue) {
		this.portfolioCode = portfolioCode;
		this.assetCode = assetCode;
		this.totalvalue = totalValue;
	}

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public double getTotalvalue() {
		return totalvalue;
	}
	
	
}
