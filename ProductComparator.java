package com.codegnan.collections;

import java.util.Comparator;

public class ProductComparator implements Comparator<Product>{

	@Override
	public int compare(Product p1, Product p2) {
		//return Integer.compare(p1.getId(),p2.getId());--integer
		return -p1.getName().compareTo(p2.getName());
	}
	

}


