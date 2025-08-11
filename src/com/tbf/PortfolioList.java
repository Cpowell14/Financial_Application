package com.tbf;

import java.util.Iterator;

public class PortfolioList<T> implements Iterable<T> {
	
	private PortfolioNode<T> head;
	private int size;
	
	public PortfolioList() {
		this.head = null;
		this.size = 0;
	}
	
	public PortfolioNode<T> getHead() {
		return this.head;
	}
	
	public T getAt(int index) {
		if(index < 0 || index > this.getSize()) {
			throw new IllegalArgumentException("Index is out of bounds");
		}
		PortfolioNode <T> current = head;
		int i = 0;
		while(i<index) {
			current = current.getNext();
			i++;
		}
		return current.getObject();
	}
	
	private PortfolioNode<T> getNode(int index) {
		if(index < 0 || index > this.getSize()) {
			throw new IllegalArgumentException("Index is out of bounds");
		}
		PortfolioNode <T> current = head;
		int i = 0;
		while(i<index) {
			current = current.getNext();
			i++;
		}
		return current;
	}
	
	public void add(T object) {
		PortfolioNode<T> newPortfolio = new PortfolioNode<T>(object);
		if(this.head == null) {
			this.head = newPortfolio;
			size++;
			return;
		} else {
			insert(object, size);
		}
	}
	
	public void insert(T object, int index) {
		if(index < 0 || index > this.getSize()) {
			throw new IllegalArgumentException("Index is out of bounds");
		}
		PortfolioNode <T> newPortfolio = new PortfolioNode<T>(object);
		if(this.head == null) {
			this.head = newPortfolio;
			this.size++;
			return;
		} else if(index == 0) {
			newPortfolio.setNext(this.head);
			this.head = newPortfolio;
			this.size++;
			return;
		}
		PortfolioNode <T> lastPortfolio = this.getNode(index - 1);
		newPortfolio.setNext(lastPortfolio.getNext());
		lastPortfolio.setNext(newPortfolio);
		this.size++;
	}
	
	public void remove(int index) {
		if(index < 0 || index > this.getSize()) {
			throw new IllegalArgumentException("Index is out of bounds");
		}
		PortfolioNode<T> lastPortfolio = this.getNode(index - 1);
		PortfolioNode<T> thisPortfolio = this.getNode(index);
		lastPortfolio.setNext(thisPortfolio.getNext());
		
	}
	
	public int getSize() {
		return size;
	}
	
	public boolean isEmpty() {
		return head == null;
	}

	public Iterator<T> iterator() {
		return new PortfolioIterator<T>(this);
	}

}
