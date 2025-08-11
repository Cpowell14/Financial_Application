package com.tbf;

//This is a class that models the clients for TBF Financial
public class Person {

	private String personCode;
	private String broker;
	private String lastName;
	private String firstName;
	private Address address;
	private PortfolioList<String> emails ;
	
	public Person(String code, String broker, String lastName, String firstName, Address address, PortfolioList<String> emails) {
		this.personCode = code;
		this.broker = broker;
		this.lastName = lastName;
		this.firstName = firstName;
		this.address = address;
		this.emails = emails;
	}

	public String getCode() {
		return personCode;
	}

	public String getBroker() {
		return broker;
	}

	public String getLastName() {
		return lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public Address getAddress() {
		return address;
	}

	public PortfolioList<String> getEmailArray() {
		
		return emails;
	}

	
}
