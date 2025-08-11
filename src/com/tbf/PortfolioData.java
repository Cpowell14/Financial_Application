package com.tbf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** 
 * This is a collection of utility methods that define a general API for 
 * interacting with the database supporting this application. 
 * 
 */
public class PortfolioData {
		
	// A method that adds a country record to the Database
	
	public static void addCountry(Connection conn, String country) {
		String query = "insert into Country(title) values (?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, country);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	// A method that finds the CountryId of any Country in the Database 
	
	public static int gatherCountryId(Connection conn, String country) {
		String query = "select countryId from Country where title = (?);";
		PreparedStatement ps = null;
		ResultSet rs = null;
		int countryId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, country);
			rs = ps.executeQuery();
			while(rs.next()) {
			countryId = rs.getInt("countryId");
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return countryId;
	}

	// A methods that adds a State record to the Database
	
	public static void addState(Connection conn, String state) {
		String query = "insert into State(abbreviation) values (?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, state);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	// A method that finds the StateId of any State in the Database
	
	public static int gatherStateId(Connection conn, String state) {
		String query = "select stateId from State where abbreviation = (?);";
		PreparedStatement ps = null;
		ResultSet rs = null;
		int stateId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, state);
			rs = ps.executeQuery();
			while(rs.next()) {
			stateId = rs.getInt("stateId");
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return stateId;
	}
	
	// A method that adds an Address record into the Database using State and Country Ids

	public static void addAddress(Connection conn, String street, String city, String zip, int stateId,
			int countryId) {
		String query = "insert into Address(street, city, zipcode, stateId, countryId) values (?,?,?,?,?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, street);
			ps.setString(2, city);
			ps.setString(3, zip);
			ps.setInt(4, stateId);
			ps.setInt(5, countryId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	// A method that finds any Address in the Database and returns its AddressId

	public static int gatherAddressId(Connection conn, String street, String city) {
		String query = "select addressId from Address where street = ? and city = ?;";
		PreparedStatement ps = null;
		ResultSet rs = null;
		int addressId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, street);
			ps.setString(2, city);
			rs = ps.executeQuery();
			rs.next();
			addressId = rs.getInt("addressId");
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return addressId;
	}

	/**
	 * Method that removes every person record from the database
	 */
	public static void removeAllPersons() {
		Connection conn = DatabaseLoading.loadDatabase();
		String query = "delete from Email;";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioManager";

		try {
			ps = conn.prepareStatement(query);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioBeneficiary";

		try {
			ps = conn.prepareStatement(query);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioOwner";

		try {
			ps = conn.prepareStatement(query);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Person";

		try {
			ps = conn.prepareStatement(query);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	// A method that retrieves a PersonId when give their personCode 
	
	public static int getPersonId(String personCode) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select personId from Person where personCode = ?;";
		int personId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, personCode);
			rs = ps.executeQuery();
			while(rs.next()) {
			personId = rs.getInt("personId");
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return personId;
	}	
	

	/**
	 * Removes the person record from the database corresponding to the provided
	 * <code>personCode</code>
	 * 
	 * @param personCode
	 */
	public static void removePerson(String personCode) {

		Connection conn = DatabaseLoading.loadDatabase();
		String query = "delete from Email where personId = ?;";
		int personId = getPersonId(personCode);
		
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioOwner where personId = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioBeneficiary where personId = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from PortfolioManager where personId = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Person where personId = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

	}

	/**
	 * Method to add a person record to the database with the provided data. The
	 * <code>brokerType</code> will either be "E" or "J" (Expert or Junior) or
	 * <code>null</code> if the person is not a broker.
	 *
	 * @param personCode
	 * @param firstName
	 * @param lastName
	 * @param street
	 * @param city
	 * @param state
	 * @param zip
	 * @param country
	 * @param brokerType
	 */
	public static void addPerson(String personCode, String firstName, String lastName, String street, String city,
			String state, String zip, String country, String brokerType, String secBrokerId) {

		Connection conn = DatabaseLoading.loadDatabase();
		
		// Creates the required information for the Address and gathers Ids for the insertion of a Person
		
		addCountry(conn, country);
		int countryId = gatherCountryId(conn, country);

		addState(conn, state);
		int stateId = gatherStateId(conn, state);

		addAddress(conn, street, city, zip, stateId, countryId);
		int addressId = gatherAddressId(conn, street, city);

		String query = "insert into Person(personCode, brokerType, brokerCode, firstName, lastName, addressId) "
				+ "values (?,?,?,?,?,?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, personCode);
			ps.setString(2, brokerType);
			ps.setString(3, secBrokerId);
			ps.setString(4, firstName);
			ps.setString(5, lastName);
			ps.setInt(6, addressId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Adds an email record corresponding person record corresponding to the
	 * provided <code>personCode</code>
	 *
	 * @param personCode
	 * @param email
	 */
	public static void addEmail(String personCode, String email) {
		Connection conn = DatabaseLoading.loadDatabase();

		String query = "insert into Email(personId, email) values (?,?);";
		int personId = getPersonId(personCode);
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.setString(2, email);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Removes all asset records from the database
	 */
	public static void removeAllAssets() {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "delete from Deposit;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Stock;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Investment;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Asset;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Removes the asset record from the database corresponding to the provided
	 * <code>assetCode</code>
	 * 
	 * @param assetCode
	 */
	public static void removeAsset(String assetCode) {

		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "delete from Stock where assetCode = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Deposit where assetCode = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Investment where assetCode = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		query = "delete from Asset where assetCode = ?;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	// A method that retrieves any AssetId give its specific assetCode

	public static String getAssetId(String assetCode) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select assetId from Asset where assetCode = ?;";
		String assetId = "";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			rs = ps.executeQuery();
			rs.next();
			assetId = rs.getString("assetId");
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return assetId;
	}

	/**
	 * * Adds a deposit account asset record to the database with the provided data.
	 * 
	 * @param assetCode
	 * @param label
	 * @param apr       - Annual Percentage Rate on the scale [0, 1]
	 */
	public static void addDepositAccount(String assetCode, String label, double apr) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "insert into Asset(assetCode, label) values (?,?);";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.setString(2, label);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		String assetId = getAssetId(assetCode);

		String query2 = "insert into Deposit(assetId, apr) values (?,?);";
		try {
			ps = conn.prepareStatement(query2);
			ps.setString(1, assetId);
			ps.setDouble(2, apr);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Adds a private investment asset record to the database with the provided
	 * data.
	 *
	 * @param assetCode
	 * @param label
	 * @param quarterlyDividend
	 * @param baseRateOfReturn  on the scale [0, 1]
	 * @param baseOmega
	 * @param totalValue
	 */
	public static void addPrivateInvestment(String assetCode, String label, Double quarterlyDividend,
			Double baseRateOfReturn, Double baseOmega, Double totalValue) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "insert into Asset(assetCode, label) values (?,?);";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.setString(2, label);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		String assetId = getAssetId(assetCode);

		String query2 = "insert into Investment(assetId, quarterlyDividend, rateOfReturn, omega, totalValue) values (?,?,?,?,?);";
		try {
			ps = conn.prepareStatement(query2);
			ps.setString(1, assetId);
			ps.setDouble(2, quarterlyDividend);
			ps.setDouble(3, baseRateOfReturn);
			ps.setDouble(4, baseOmega);
			ps.setDouble(5, totalValue);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
			
	}

	/**
	 * Adds a stock asset record to the database with the provided data.
	 *
	 * @param assetCode
	 * @param label
	 * @param quarterlyDividend
	 * @param baseRateOfReturn  on the scale [0, 1]
	 * @param beta              * @param stockSymbol
	 * @param sharePrice
	 */
	public static void addStock(String assetCode, String label, Double quarterlyDividend, Double baseRateOfReturn,
			Double beta, String stockSymbol, Double sharePrice) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "insert into Asset(assetCode, label) values (?,?);";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, assetCode);
			ps.setString(2, label);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		String assetId = getAssetId(assetCode);

		String query2 = "insert into Stock(assetId, quarterlyDividend, rateOfReturn, betaMeasure, symbol, price) values (?,?,?,?,?,?);";
		try {
			ps = conn.prepareStatement(query2);
			ps.setString(1, assetId);
			ps.setDouble(2, quarterlyDividend);
			ps.setDouble(3, baseRateOfReturn);
			ps.setDouble(4, beta);
			ps.setString(5, stockSymbol);
			ps.setDouble(6, sharePrice);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
			
	}

	/**
	 * Removes all portfolio records from the database
	 */
	public static void removeAllPortfolios() {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;

		String query = "delete from PortfolioAsset;";
		try {
			ps = conn.prepareStatement(query);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		
		String query2 = "delete from Portfolio";
		try {
			ps = conn.prepareStatement(query2);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Removes the portfolio record from the database corresponding to the provided
	 * <code>portfolioCode</code>
	 *
	 * @param portfolioCode
	 */
	public static void removePortfolio(String portfolioCode) {

		Connection connector = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
		int portfolioId = 0;

		String query1 = "select portfolioId from Portfolio where portfolioCode = ?;";

		try {
			ps = connector.prepareStatement(query1);
			ps.setString(1, portfolioCode);
			rs = ps.executeQuery();
			rs.next();
			portfolioId = rs.getInt("portfolioId");
	
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		String query2 = "delete from PortfolioAsset where portfolioId = ?;";
		try {
			ps = connector.prepareStatement(query2);
			ps.setInt(1, portfolioId);
			ps.executeUpdate();
	
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}


		String query3 = "delete from Portfolio where portfolioId = ?;";
		try {
			ps = connector.prepareStatement(query3);
			ps.setInt(1, portfolioId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		try {
			if (connector != null && !connector.isClosed()) {
				connector.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	// A method that adds a PortfolioOwner into the Database
	
	public static void addPortfolioOwner(Connection conn, int personId) {
		String query = "insert into PortfolioOwner(personId) values (?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	// A method that adds a PortfolioBeneficiary into the Database
	
	public static void addPortfolioBeneficiary(Connection conn, int personId) {
		String query = "insert into PortfolioBeneficiary(personId) values (?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	// A method that adds a PortfolioManager into the Database
	
	public static void addPortfolioManager(Connection conn, int personId) {
		String query = "insert into PortfolioManager(personId) values (?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	// A method that retrieves an OwnerId given their PersonId
	
	public static int getOwnerId(int personId) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select ownerId from PortfolioOwner where personId = ?;";
		int ownerId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			rs = ps.executeQuery();
			rs.next();
			ownerId = rs.getInt("ownerId");
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return ownerId;
	}
	
	// A method that retrieves any BeneficiaryId give their PersonId
	
	public static int getBeneficiaryId(int personId) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select beneficiaryId from PortfolioBeneficiary where personId = ?;";
		int benId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			rs = ps.executeQuery();
			rs.next();
			benId = rs.getInt("beneficiaryId");
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return benId;
	}
	
	// A method that retrieves any ManagerId given their PersonId
	
	public static int getManagerId(int personId) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select managerId from PortfolioManager where personId = ?;";
		int managerId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, personId);
			rs = ps.executeQuery();
			rs.next();
			managerId = rs.getInt("managerId");
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return managerId;
	}
	
	/**
	 * Adds a portfolio records to the database with the given data. If the
	 * portfolio has no * beneficiary, the <code>beneficiaryCode</code> will be
	 * <code>null</code>
	 *
	 * @param portfolioCode
	 * @param ownerCode
	 * @param managerCode
	 * @param beneficiaryCode
	 */
	public static void addPortfolio(String portfolioCode, String ownerCode, String managerCode,
			String beneficiaryCode) {

		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		
		int owner = getPersonId(ownerCode);
		int man = getPersonId(managerCode);
		int ben = getPersonId(beneficiaryCode);
		
		addPortfolioOwner(conn, owner);
		addPortfolioManager(conn, man);
		addPortfolioBeneficiary(conn, ben);
		
		
		int ownerId = getOwnerId(owner);
		int managerId = getManagerId(man);
		int beneficiaryId = getBeneficiaryId(ben);

		String query = "insert into Portfolio(portfolioCode, ownerId, managerId, beneficiaryId) values (?,?,?,?);";
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, portfolioCode);
			ps.setInt(2, ownerId);
			ps.setInt(3, managerId);
			ps.setInt(4, beneficiaryId);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	
	// A method that retrieves any PortfolioId given its PortfolioCode
	
	public static int getPortfolioId(String portfolioCode) {
		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		ResultSet rs = null;
	
		String query = "select portfolioId from Portfolio where portfolioCode = ?;";
		int portfolioId = 0;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, portfolioCode);
			rs = ps.executeQuery();
			rs.next();
			portfolioId = rs.getInt("portfolioId");
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		try {
			if(ps != null && !ps.isClosed()) {
			ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(rs != null && !ps.isClosed()) {
				rs.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if(conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e){
			throw new RuntimeException(e);
		}
		

		return portfolioId;
	}

	/**
	 * Associates the asset record corresponding to <code>assetCode</code> with the
	 * portfolio corresponding to the provided <code>portfolioCode</code>. The third
	 * parameter, <code>value</code> is interpreted as a <i>balance</i>, <i>number
	 * of shares</i> or <i>stake percentage</i> (on the scale [0, 1]) depending on
	 * the type of asset the <code>assetCode</code> is associated with.
	 * 
	 * @param portfolioCode
	 * @param assetCode
	 * @param value
	 */
	public static void addAsset(String portfolioCode, String assetCode, double value) {

		Connection conn = DatabaseLoading.loadDatabase();
		PreparedStatement ps = null;
		
		int portfolioId = getPortfolioId(portfolioCode);
		String assetId = getAssetId(assetCode);

		String query = "insert into PortfolioAsset(portfolioId, assetId, totalValue) values (?,?,?);";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, portfolioId);
			ps.setString(2, assetId);
			ps.setDouble(3, value);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

	}
}
