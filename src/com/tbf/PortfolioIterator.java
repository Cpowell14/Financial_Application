package com.tbf;

import java.util.Iterator;

public class PortfolioIterator<T> implements Iterator<T> {
	
	private PortfolioNode<T> current;
	
	public PortfolioIterator(PortfolioList<T> list) {
		current = list.getHead();
	}
	
	public T next() {
		T object = current.getObject();
		current = current.getNext();
		return object;
	}
	
	public boolean hasNext() {
		return current != null;
	}
}
