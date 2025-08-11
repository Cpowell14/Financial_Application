// This class contains the description of a Portfolio and different methods used with them.

package com.tbf;


public class Portfolio implements Comparable<Portfolio> {

	private String portfolioCode;
	private Person owner;
	private Person manager;
	private Person beneficiary;
	private PortfolioList<Asset> assets;
	
	public Portfolio(String portfolioCode, Person owner, Person manager, Person beneficiary, 
			PortfolioList<Asset> assets) {
		this.portfolioCode = portfolioCode;
		this.owner = owner;
		this.manager = manager;
		this.beneficiary = beneficiary;
		this.assets = assets;
	}
	

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public Person getOwner() {
		return owner;
	}

	public Person getManager() {
		return manager;
	}

	public Person getBeneficiary() {
		return beneficiary;
	}

	public PortfolioList<Asset> getAssets() {
		return assets;
	}
	

	// This method takes in a single Portfolio and calculates its total value
	public static double getPortfolioValue(Portfolio p) {
		double totalValue = 0.0;
		double value = 0.0;

		for (Asset a : p.getAssets()) {
			String type = a.getType();
			if (type.contentEquals("D")) {
				Deposit d = (Deposit) a;
				value = d.getBalance();
				totalValue += value;
			} else if (type.contentEquals("S")) {
				Stock s = (Stock) a;
				value = s.getNumShares() * s.getSharePrice();
				totalValue += value;
			} else if (type.contentEquals("P")) {
				Investment i = (Investment) a;
				value = i.getTotalValue() * i.getPercentOwned();
				totalValue += value;
			}
		}
		// Runs through each asset in the portfolio and adds up their total value.

		return totalValue;

	}
	// This method takes in a List of Portfolios and outputs a chart reporting each
	// to standard output
	public static void getPortfolioSummary(PortfolioList<Portfolio> portfolios) {

		System.out.println("Portfolio Summary Report");
		System.out.println("============================================"
				+ "============================================" + "============================================");
		System.out.printf("%s %10s %20s %16s %22s %19s %9s %14s\n", "Porfolio", "Owner", "Manager", "Fees",
				"Commissions", "Weighted Risk", "Return", "Total");
		// Header for the chart

		double totalSummaryFees = 0.0;
		double totalCommissions = 0.0;
		double totalSummaryReturn = 0.0;
		double totalSummaryValue = 0.0;

		for (Portfolio p : portfolios) {

			String portCode = p.getPortfolioCode();
			String owner = p.getOwner().getLastName() + ", " + p.getOwner().getFirstName();
			String manager = p.getManager().getLastName() + "," + p.getManager().getFirstName();
			String ownBroker = p.getOwner().getBroker();
			String manBroker = p.getManager().getBroker();
			String oBroker[] = ownBroker.split(",", -1);
			String mBroker[] = manBroker.split(",", -1);
			String portBroker = null;
			// Creates String fields to piece to together the people information

			double fees = 0.0;
			int assetCounter = 0;

			if (oBroker[0].contentEquals("E") || mBroker[0].contentEquals("E")) {
				fees = 0;
				portBroker = "E";
			} else if (oBroker[0].contentEquals("J") || mBroker[0].contentEquals("J")) {
				fees = 75.00;
				portBroker = "J";
			}
			// Checks each persons broker code to see what kind of fees/commissions they
			// have.

			PortfolioList<Asset> portAssets = p.getAssets();

			assetCounter = portAssets.getSize();
			fees = fees * assetCounter;
			// Tallies the fees based on how many assets the owner has.
			double risk = 0.0;
			double amountOfReturn = 0.0;
			double totalPortfolioValue = getPortfolioValue(p);
			for(Asset a : portAssets) {
			// Gathers the total value of each asset in the portfolio
			
				String type = a.getType();
				if (type.contentEquals("D")) {
					Deposit d = (Deposit) a;
					amountOfReturn += d.getReturn();
					
					risk += 0 * (d.getBalance() / totalPortfolioValue);
				} else if (type.contentEquals("S")) {
					Stock s = (Stock) a;
					amountOfReturn += s.getAnnualReturn();
					risk += s.getBetaMeasure() * ((s.getNumShares() * s.getSharePrice() / totalPortfolioValue));
				} else if (type.contentEquals("P")) {
					Investment i = (Investment) a;
					amountOfReturn += i.getExpectedReturn();
					risk += i.getOmegaMeasure() * ((i.getTotalValue() * i.getPercentOwned()) / totalPortfolioValue);
				}
			}
			// Determines the risk and the amount annually returned.

			double commission = 0.0;
			if (portBroker != null) {
				if (portBroker.contentEquals("E")) {
					commission = amountOfReturn * 0.0375;
				} else if (portBroker.contentEquals("J")) {
					commission = amountOfReturn * 0.0125;
				}
			}
			// Determines the commission.

			System.out.printf("%-13s %-18s %-19s $%-15.2f $%-15.2f %-16.4f $%-14.2f $%-15.2f\n", portCode, owner,
					manager, fees, commission, risk, amountOfReturn, totalPortfolioValue);
			totalSummaryFees += fees;
			totalCommissions += commission;
			totalSummaryReturn += amountOfReturn;
			totalSummaryValue += totalPortfolioValue;
			// Sums up all values found for final summary.

		}
		System.out.printf("%132s\n",
				"---------------------------------------------------------------------------------------------------");
		System.out.printf("%52s $%-15.2f $%-32.2f $%-15.2f $%-5.2f\n\n", "Totals             ", totalSummaryFees,
				totalCommissions, totalSummaryReturn, totalSummaryValue);
		// Prints out final summary.
	}

	// This method takes in a List of Portfolios and outputs a detailed summary to
	// the standard output.
	public static void getDetailedPortfolioSummary(PortfolioList<Portfolio> portfolios) {

		System.out.println("Porfolio Details");
		System.out.println("================================================================================");
		// Creates a Header for this summary.

		for (Portfolio p : portfolios) {
			System.out.println("Portfolio " + p.getPortfolioCode());
			System.out.println("-------------------------------------");

			String ownerName = p.getOwner().getLastName() + ", " + p.getOwner().getFirstName();
			PortfolioList<String> ownerEmails = p.getOwner().getEmailArray();
			String ownerEmail = "|";
			for(String email : ownerEmails) {
				ownerEmail = ownerEmail + " " + email + " |";
			}
			String ownerAddressStreet = p.getOwner().getAddress().getStreet();
			String ownerAddress = p.getOwner().getAddress().getCity() + ", " + p.getOwner().getAddress().getState()
					+ " " + p.getOwner().getAddress().getCountry() + " " + p.getOwner().getAddress().getZipCode();
			System.out.printf("Owner:\n%s\n%s\n%s\n%s\n", ownerName, ownerEmail, ownerAddressStreet, ownerAddress);
			// Gathers and prints out all owner information.

			String managerName = p.getManager().getLastName() + ", " + p.getManager().getFirstName();
			// Prints out the manager's full name.

			System.out.println("Manager: ");
			System.out.println(managerName);
			System.out.println("Beneficiary:");
			if (p.getBeneficiary() != null) {
				String benName = p.getBeneficiary().getLastName() + ", " + p.getBeneficiary().getFirstName();
				PortfolioList<String> benEmails = p.getBeneficiary().getEmailArray();
				String benEmail = "|";
				for(String email : benEmails) {
					benEmail = benEmail + " " + email + " |";
				}
				String benAddressStreet = p.getBeneficiary().getAddress().getStreet();
				String benAddress = p.getBeneficiary().getAddress().getCity() + ", "
						+ p.getBeneficiary().getAddress().getState() + " "
						+ p.getBeneficiary().getAddress().getCountry() + " "
						+ p.getBeneficiary().getAddress().getZipCode();
				System.out.printf("%s\n%s\n%s\n%s\n", benName, benEmail, benAddressStreet, benAddress);
			} else {
				System.out.println("none");
			}
			// Gathers and prints out all beneficiary's information.

			System.out.printf("\n\nAssets\n");
			System.out.printf("%-20s %-40s %-20s %-20s %-21s %-20s\n", "Code", "Asset", "Return Rate", "Risk",
					"Annual Return", "Value");
			// Another header for the asset information.

			double totalRisk = 0.0;
			double totalReturn = 0.0;
			double totalValue = getPortfolioValue(p);
			double value = 0.0;
			// Sets variables and calculates the portfolio's total value.

			for (Asset a : p.getAssets()) {
				String code = a.getCode();
				String label = a.getLabel();
				String type = a.getType();
				double returnRate = 0.0;
				double risk = 0.0;
				double annualReturn = 0.0;

				if (type.contentEquals("D")) {
					Deposit d = (Deposit) a;
					returnRate = d.getRateOfReturn() * 100;
					risk = 0.0;
					annualReturn = d.getReturn();
					value = d.getBalance();
				} else if (type.contentEquals("S")) {
					Stock s = (Stock) a;
					returnRate = s.getRateOfReturn() * 100;
					risk = s.getBetaMeasure();
					annualReturn = s.getAnnualReturn();
					value = s.getNumShares() * s.getSharePrice();
				} else if (type.contentEquals("P")) {
					Investment i = (Investment) a;
					returnRate = i.getExpectedRate();
					risk = i.getOmegaMeasure();
					annualReturn = i.getExpectedReturn();
					value = i.getTotalValue() * i.getPercentOwned() / 100;
				}
				// Calculates the rate of return, risk, annual return, and value of each of the
				// assets.

				System.out.printf("%-20s %-40s %-20.2f %-20.2f $%-20.2f $%-20.2f\n", code, label, returnRate, risk,
						annualReturn, value);
				totalRisk += risk * (value / totalValue);
				totalReturn += annualReturn;
				// Prints out the calculated information to the standard output.

			}
			System.out.printf("%136s\n", "--------------------------------------------------------------------------");
			System.out.printf("%82s %-20.4f $%-20.2f $%-20.2f\n", "Totals              ", totalRisk, totalReturn,
					totalValue);
			System.out.printf("\n\n");
			// Prints the information from each column summed up.

		}

	}
	
	public int compareByLastName(Portfolio o) {
		return this.getOwner().getLastName().compareTo(o.getOwner().getLastName());
	}
	
	public int compareByBroker(Portfolio o) {
		return this.getManager().getBroker().compareTo(o.getManager().getBroker());
	}
	
	public int compareTo(Portfolio o) {
		return 0;
	}

}
