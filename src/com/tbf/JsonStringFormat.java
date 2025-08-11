
//This class builds Json formatted strings from lists of objects
package com.tbf;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class JsonStringFormat {

	public static String jsonPerson() {

		Gson result = new GsonBuilder().setPrettyPrinting().create();
		PortfolioList<Person> people = DataLoading.parsePersonData();
		String json = result.toJson(people);
		return json;
	}

	public static String jsonAsset() {

		Gson result = new GsonBuilder().setPrettyPrinting().create();
		PortfolioList<Asset> asset = DataLoading.parseAssetData();
		String json = result.toJson(asset);
		return json;
	}
	
	public static String jsonPortfolio() {
		Gson result = new GsonBuilder().setPrettyPrinting().create();
		PortfolioList<Portfolio> porfolio = DataLoading.parsePortfolioData();
		String json = result.toJson(porfolio);
		System.out.println(json);
		return json;
	}
}
