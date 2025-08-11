package com.tbf;

public class PortfolioNode<T> {
	
	private T object;
	private PortfolioNode<T> next;
	
	public PortfolioNode(T object) {
		super();
		this.object = object;
	}
	
	public T getObject() {
		return object;
	}
	
	public void setObject(T object) {
		this.object = object;
	}
	
	public PortfolioNode <T> getNext() {
		return next;
	}
	
	public void setNext(PortfolioNode<T> next) {
		this.next = next;
	}
	
	public boolean hasNext() {
		return this.next != null;
	}
}
