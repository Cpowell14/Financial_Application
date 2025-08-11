
//This class contains a main method which writes the Json strings to the output files
package com.tbf;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class DataConverter {

	public static void main(String args[]) {
		try {

			Writer peopleOutput = new FileWriter("data/Persons.json");
			peopleOutput.write("{\r\n" + "\"persons\": ");
			peopleOutput.write(JsonStringFormat.jsonPerson());
			peopleOutput.write("}");
			peopleOutput.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// Formats the people list into JSON and writes it to a JSON file

		try {
			Writer assetsOutput = new FileWriter("data/Assets.json");
			assetsOutput.write("{\r\n" + "\"assets\": ");
			assetsOutput.write(JsonStringFormat.jsonAsset());
			assetsOutput.write("}");
			assetsOutput.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// Formats the asset list into JSON and writes it to a JSON file

	}

}
