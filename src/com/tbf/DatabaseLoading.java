package com.tbf;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

	public class DatabaseLoading {

		// Creates Connection to the database
		
		public static Connection loadDatabase() {
			String url = "jdbc:mysql://cse.unl.edu/cpowell?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
			String username ="cpowell";
			String password = "V5eLbFo7";
			String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
			try {
				Class.forName(DRIVER_CLASS).getDeclaredConstructor().newInstance();
			} catch(Exception e) {
				throw new RuntimeException(e);
			}
			Connection connector = null;
			
			try {
				connector = DriverManager.getConnection(url, username, password);
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			
			return connector;
		}
		
		// Imports all Person records from the database
		
		public static PortfolioList<Person> importPersonRecords(Connection connector) {
			PortfolioList<Person> people = new PortfolioList<Person>();
			String query = " select p.personId, p.brokerType, p.brokerCode, p.firstName, p.lastName, a.street, a.city, s.abbreviation as 'state', a.zipcode, c.title as 'country', e.email\r\n" + 
					"		from Person p left join Address a on a.addressId = p.addressId \r\n" + 
					"		left join State s on s.stateId = a.stateId left join Country c on c.countryId = a.countryId\r\n" + 
					"		left join Email e on e.personId = p.personId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				while(rs.next()) {
					PortfolioList<String> emailList = new PortfolioList<String>();
					String personCode = rs.getString("personId");
					String brokerType = rs.getString("brokertype");
					String brokerCode = rs.getString("brokerCode");
					String lastName = rs.getString("lastName");
					String firstName = rs.getString("firstName");
					String street = rs.getString("street");
					String city = rs.getString("city");
					String state = rs.getString("state");
					String country = rs.getString("country");
					String zipcode = rs.getString("zipcode");
					String email = rs.getString("email");
					if(email != null) {
						emailList.add(email);
					}
					Address address = new Address(street, city, state, zipcode, country);
					String broker = "";
					if(brokerType != null) {
						broker = brokerType + "," + brokerCode;
					}
					Person p = new Person(personCode, broker, lastName, firstName, address, emailList);
					people.add(p);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return people;
		}
		
		// Imports all Stock records from database
		
		public static PortfolioList<Stock> importStockRecords(Connection connector) {
			PortfolioList<Stock> stocks = new PortfolioList<Stock>();
			String query = "select a.assetCode, a.label, s.quarterlyDividend, s.rateOfReturn, s.betaMeasure, s.symbol, s.price "
								+ 	"from Stock s join Asset a on s.assetId = a.assetId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				while(rs.next()) {
					String assetCode = rs.getString("assetCode");
					String label = rs.getString("label");
					double quarterly = rs.getDouble("quarterlyDividend");
					double rateOfReturn = rs.getDouble("rateOfReturn");
					double betaMeasure = rs.getDouble("betaMeasure");
					String symbol = rs.getString("symbol");
					double sharePrice = rs.getDouble("price");
					Stock s = new Stock(assetCode, "S", label, quarterly, rateOfReturn, betaMeasure, symbol, sharePrice);
					stocks.add(s);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return stocks;
		} 
		
		// Imports all investment records from the database
		
		public static PortfolioList<Investment> importInvestmentRecords(Connection connector) {
			PortfolioList<Investment> invests = new PortfolioList<Investment>();
			String query = "select a.assetCode, a.label, i.quarterlyDividend, i.rateOfReturn, i.omega, i.totalValue "
							+ "from Investment i join Asset a on i.assetId = a.assetId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				while(rs.next()) {
					String code = rs.getString("assetCode");
					String label = rs.getString("label");
					double quarterly = rs.getDouble("quarterlyDividend");
					double returnRate = rs.getDouble("rateOfReturn");
					double omega = rs.getDouble("omega");
					double value = rs.getDouble("totalValue");
					Investment i = new Investment(code, "P", label, quarterly, returnRate, omega, value);
					invests.add(i);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return invests;
		}
		
		// Imports all the Deposit records from the Database
		
		public static PortfolioList<Deposit> importDepositRecords(Connection connector) {
			PortfolioList<Deposit> deposits = new PortfolioList<Deposit>();
			String query = "select a.assetCode, a.label, d.apr from Deposit d join Asset a on d.assetId = a.assetId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				while(rs.next()) {
					String code = rs.getString("assetCode");
					String label = rs.getString("label");
					Double apr = rs.getDouble("apr");
					Deposit d = new Deposit(code, "D", label, apr);
					deposits.add(d);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return deposits;
		}
		
		// Imports all the Portfolio Asset records from the database
		
		public static PortfolioList<PortfolioAsset> importPortfolioAssets(Connection connector) {
			PortfolioList<PortfolioAsset> portfolioAssets = new PortfolioList<PortfolioAsset>();
			String query = "select a.assetCode, p.portfolioCode, pa.totalValue from Asset a join "
					+ "PortfolioAsset pa on pa.assetId = a.assetId join Portfolio p on p.portfolioId = pa.portfolioId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				while(rs.next()) {
					String assetCode = rs.getString("assetCode");
					String portfolioCode = rs.getString("portfolioCode");
					Double totalValue = rs.getDouble("totalValue");
					PortfolioAsset pa = new PortfolioAsset(portfolioCode, assetCode, totalValue);
					portfolioAssets.add(pa);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return portfolioAssets;
		}
		
		// Collects seperate lists of assets and combines them into one large asset list
		
		public static PortfolioList<Asset> collectAssets(PortfolioList<Deposit> d, PortfolioList<Investment> i, PortfolioList<Stock> s) {
			PortfolioList<Asset> assets = new PortfolioList<Asset>();
			for(Deposit de : d) {
				assets.add(de);
			}
			for(Investment in : i) {
				assets.add(in);
			}
			for(Stock st : s) {
				assets.add(st);
			}
			return assets;
		}
		
		// Combines assets and people and creates designated Portfolios
		
		public static PortfolioList<Portfolio> importPortfolioRecords(Connection connector, PortfolioList<Person> p, PortfolioList<Asset> a, PortfolioList<PortfolioAsset> pa) {
			PortfolioList<Portfolio> portfolios = new PortfolioList<Portfolio>();
			String query = "select p.portfolioId, p.portfolioCode, a.assetId, a.assetCode, po.personId as \"owner\", " +
					       "pb.personId as \"ben\", pm.personId as \"man\" from Portfolio p join\r\n" +
						   "PortfolioAsset pa on p.portfolioId = pa.portfolioId join Asset a on pa.assetId = a.assetId\r\n" +
						   "join PortfolioOwner po on p.ownerId = po.ownerId\r\n" +
						   "join PortfolioBeneficiary pb on p.beneficiaryId = pb.beneficiaryId\r\n" +
						   "join PortfolioManager pm on p.managerId = pm.managerId order by portfolioId;";
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				ps = connector.prepareStatement(query);
				rs = ps.executeQuery();
				String portfolioCode = "";
				while(rs.next()) {

					PortfolioList<Asset> portAssets = new PortfolioList<Asset>();
					portfolioCode = rs.getString("portfolioCode");
					String tempCode = rs.getString("assetCode");
					String ownerId = rs.getString("owner");
					String benId = rs.getString("ben");
					String manId = rs.getString("man");
					Person owner = null;
					Person manager = null;
					Person beneficiary = null;
					for (Person pe : p) {
						String personCode = pe.getCode();
						if (ownerId.contentEquals(personCode)) {
							owner = pe;
						} 
						if (manId.contentEquals(personCode)) {
							manager = pe;
						}
						if (benId.contentEquals(personCode)) {
							beneficiary = pe;  
						}
					}
					
					// Adds the first asset to the Portfolio
					
					for (Asset as : a) {
						String assetCode = as.getCode();
						if(tempCode.contentEquals(assetCode)) {
							for(PortfolioAsset aa : pa) {
								String secondCode = aa.getAssetCode();
								if(assetCode.contentEquals(secondCode)) {
									double assetValue = aa.getTotalvalue();
									if(as.getType().contentEquals("P")) {
										Investment i = new Investment((Investment) as, assetValue);
										portAssets.add(i);
									} else if(as.getType().contentEquals("D")) {
										Deposit d = new Deposit((Deposit) as, assetValue);
										portAssets.add(d);
									} else if(as.getType().contentEquals("S")) {
										Stock s = new Stock((Stock) as, assetValue);
										portAssets.add(s);
									}
								}
							}
						}
					}
					
					// Repeats to check if there more than one asset per Portfolio
					
						while(rs.next() && portfolioCode.contentEquals(rs.getString("portfolioCode"))) {
							tempCode = rs.getString("assetCode");
							for (Asset as : a) {
								String assetCode = as.getCode();
								if(tempCode.contentEquals(assetCode)) {
									for(PortfolioAsset aa : pa) {
										String secondCode = aa.getAssetCode();
										if(assetCode.contentEquals(secondCode)) {
											double assetValue = aa.getTotalvalue();
											if(as.getType().contentEquals("P")) {
												Investment i = new Investment((Investment) as, assetValue);
												portAssets.add(i);
											} else if(as.getType().contentEquals("D")) {
												Deposit d = new Deposit((Deposit) as, assetValue);
												portAssets.add(d);
											} else if(as.getType().contentEquals("S")) {
												Stock s = new Stock((Stock) as, assetValue);
												portAssets.add(s);
											}
										}
									}
								}
							}
						}
						if(rs.previous());
					Portfolio po = new Portfolio(portfolioCode, owner, manager, beneficiary, portAssets);
					portfolios.add(po);
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(rs != null && !rs.isClosed()) {
				rs.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			try {
				if(ps != null && !ps.isClosed()) {
				ps.close();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
			return portfolios;
		}
	}

