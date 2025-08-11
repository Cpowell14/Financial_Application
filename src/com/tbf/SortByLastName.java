
// This class is a comparator class used to sort Portfolios by their owners last name.

package com.tbf;

import java.util.Comparator;

public class SortByLastName implements Comparator<Portfolio> {

	public int compare(Portfolio a, Portfolio b) {
		return a.getOwner().getLastName().compareTo(b.getOwner().getLastName());
	}
}
