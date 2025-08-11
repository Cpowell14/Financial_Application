package com.tbf;

//This is a super class that decribes properties that all TBF's assets have
public abstract class Asset {

	private String code;
	private String type;
	private String label;
	private double value;
	
	public Asset(String code, String type, String label) {
		super();
		this.code = code;
		this.type = type;
		this.label = label;
	}
	

	public String getCode() {
		return code;
	}

	public String getType() {
		return type;
	}

	public String getLabel() {
		return label;
	}
	
	public double getValue() {
		return value;
	}
	
}
