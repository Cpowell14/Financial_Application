
//This class contains two methods that takes in CSV files and converts it into objects 
package com.tbf;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DataLoading {
	

	public static PortfolioList<Person> parsePersonData() {
		PortfolioList<Person> people = new PortfolioList<Person>();
		//Creates a person list
		File f = new File("data/Persons.dat");
		Scanner s;
		try {
			s = new Scanner(f);
		} catch (FileNotFoundException fnfe) {
			throw new RuntimeException(fnfe);
		}
		//Attempts to read in the data file

		String line = s.nextLine();
		//Skips the first line

		while (s.hasNext()) {
			line = s.nextLine();
			if (!line.trim().isEmpty()) {
				Person p = null;
				Address a = null;
				String tokens[] = line.split(";", -1);
				String code = tokens[0];
				String brokerTokens[] = tokens[1].split(",");
				String broker = null;
				if(brokerTokens.length == 2) {
					broker = brokerTokens[0] + "," + brokerTokens[1];
				} else if(brokerTokens.length == 1){
					broker = brokerTokens[0] + ",";
				}
				String nameTokens[] = tokens[2].split("," , -1);
				String lastName = nameTokens[0].trim();
				String firstName = nameTokens[1].trim();
				String addressTokens[] = tokens[3].split(",");
				String street = addressTokens[0].trim();
				String city = addressTokens[1].trim();
				String state = addressTokens[2].trim();
				String zip = addressTokens[3].trim();
				String country = addressTokens[4].trim();
				String emails[]= tokens[4].split(",");
				//Splits the semicolon delimiters into the specific variables
				PortfolioList<String> emailList = new PortfolioList<String>();
				for(String e : emails) {
					emailList.add(e);
				}
				
				a = new Address(street, city, state, zip, country);
				p = new Person(code, broker, lastName, firstName, a, emailList);
				people.add(p);
				//Creates both address and person objects and adds them together to a list
			}
		}
		s.close();
		return people;
	}

	public static PortfolioList<Asset> parseAssetData() {
		PortfolioList<Asset> assets = new PortfolioList<Asset>();
		File f = new File("data/Assets.dat");
		Scanner s;
		try {
			s = new Scanner(f);
		} catch (FileNotFoundException fnfe) {
			throw new RuntimeException(fnfe);
		}
		// Attempts to read in the data file

		String line = s.nextLine();
		// Skips the amount of assets on the first line

		while (s.hasNext()) {
			line = s.nextLine();
			if (!line.trim().isEmpty()) {
				String tokens[] = line.split(";", -1);
				String code = tokens[0];
				String type = tokens[1];
				String label = tokens[2];
				// Reads in each line and delimits it by semicolons
				

				if (type.equals("D")) {

					double apr = Double.valueOf(tokens[3]);
					Deposit deposit = null;
					deposit = new Deposit(code, type, label, apr);
					assets.add(deposit);
					// Sets the specific values to those of a deposit account
					// also adds the deposit to the asset list

				} else if (type.equals("S")) {

					double quarterly = Double.valueOf(tokens[3]);
					double returnRate = Double.valueOf(tokens[4]);
					double beta = Double.valueOf(tokens[5]);
					String symbol = tokens[6];
					double price = Double.valueOf(tokens[7]);
					// Sets the values to those of a stock

					Stock stock = null;
					stock = new Stock(code, type, label, quarterly, returnRate, beta, symbol, price);
					assets.add(stock);
					// Creates a stock and adds to the asset list

				} else if (type.equals("P")) {

					double quarterly = Double.valueOf(tokens[3]);
					double returnRate = Double.valueOf(tokens[4]);
					double omega = Double.valueOf(tokens[5]);
					double value = Double.valueOf(tokens[6]);
					// Sets the values to those of a Investment
					
					Investment invest = null;
					invest = new Investment(code, type, label, quarterly, returnRate, omega, value);
					assets.add(invest);
					// Creates an investment to the assets list
				}

			}
		}
		s.close();
		return assets;
	}
	
	public static PortfolioList<Portfolio> parsePortfolioData() {
		PortfolioList<Portfolio> portfolios = new PortfolioList<Portfolio>();
		// Creates a new list of porfolios to store
		File f = new File("data/Portfolios.dat");
		Scanner s;
		try {
			s = new Scanner(f);
		} catch (FileNotFoundException fnfe) {
			throw new RuntimeException(fnfe);
		}
		// Attempts to read in the data file

		String line = s.nextLine();
		// Skips the first line

		while (s.hasNext()) {
			line = s.nextLine();
			if (!line.trim().isEmpty()) {
				String tokens[] = line.split(";", -1);
				String portCode = tokens[0];
				String ownerCode = tokens[1];
				String manCode = tokens[2];
				String benCode = tokens[3];
				String portAssetsInfo[] = tokens[4].split(",", -1);
				// Sets the values to those of a Portfolio

				Person owner = null;
				Person manager = null;
				Person beneficiary = null;
				PortfolioList<Person> people = parsePersonData();
				// Creates a list of People using the person data file

				for (Person p : people) {
					String personCode = p.getCode();
					if (ownerCode.contentEquals(personCode)) {
						owner = p;
					} 
					if (manCode.contentEquals(personCode)) {
						manager = p;
					}
					if (benCode.contentEquals(personCode)) {
						beneficiary = p;
					}
				}
				// Checks if the people in the list match those supposed to be connected to the portfolio

				
				PortfolioList<Asset> portAssets = new PortfolioList<Asset>();
				PortfolioList<Asset> assetDatabase = parseAssetData();
				// Creates two lists of Assets. One for the portfolio being created and another from the asset data file.
				for (String a : portAssetsInfo) {
					for (Asset t : assetDatabase) {
						String codeMatch = t.getCode();
						String portAssetCode[] = a.split(":", -1);
						if (codeMatch.contentEquals(portAssetCode[0])) {
							String type = t.getType();
							double value = Double.valueOf(portAssetCode[1]);
							if(type.contentEquals("D")) {
								Deposit deposit = new Deposit((Deposit) t, value);
								portAssets.add(deposit);
							} else if(type.contentEquals("S")) {
								Stock stock = new Stock((Stock) t, value);
								portAssets.add(stock);
							} else if(type.contentEquals("P")) {
								Investment investment = new Investment((Investment) t, value);
								portAssets.add(investment);
							}
						}
					}
				}
				// Checks if the assets in the data file match those in the portfolio data and adds any that do.
				
				Portfolio portfolio = new Portfolio(portCode, owner, manager, beneficiary, portAssets);
				portfolios.add(portfolio);
				// Creates a new portfolio for the List
			}
		}
		s.close();
		return portfolios;
	}

}
