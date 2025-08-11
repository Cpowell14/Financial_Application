// This is an executable class used for finding Portfolio reports

package com.tbf;

import java.sql.Connection;
import java.sql.SQLException;
//import java.util.Collections;

public class PortfolioReport {

	public static void main(String args[]) {
		
		
		Connection conn = DatabaseLoading.loadDatabase();
		PortfolioList<Person> p = new PortfolioList<Person>();
		PortfolioList<Stock> s = new PortfolioList<Stock>();
		PortfolioList<Investment> i = new PortfolioList<Investment>();
		PortfolioList<Deposit> d = new PortfolioList<Deposit>();
		PortfolioList<Asset> a = new PortfolioList<Asset>();
		PortfolioList<PortfolioAsset> pa = new PortfolioList<PortfolioAsset>();
		p = DatabaseLoading.importPersonRecords(conn);
		s = DatabaseLoading.importStockRecords(conn);
		i = DatabaseLoading.importInvestmentRecords(conn);
		d = DatabaseLoading.importDepositRecords(conn);
		pa = DatabaseLoading.importPortfolioAssets(conn);
		a = DatabaseLoading.collectAssets(d, i, s);
		PortfolioList<Portfolio> portfolios = DatabaseLoading.importPortfolioRecords(conn, p, a, pa);
		try {
			if(conn != null && !conn.isClosed()) {
			conn.close();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		
		Portfolio.getPortfolioSummary(portfolios);
		Portfolio.getDetailedPortfolioSummary(portfolios);
	}
}
