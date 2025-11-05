package com.codegnan.collections;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueCustomExample {

	public static void main(String[] args) {
		PriorityQueue<Product> productList=new PriorityQueue<Product>(new ProductComparator());
		productList.add(new Product("phone",111,25000));
		productList.add(new Product("tv",112,26000));
		productList.add(new Product("pen",100,250.65));
		productList.add(new Product("laptop",444,25000));
		Iterator<Product> itr=productList.iterator();
		while(itr.hasNext()) {
			//Product p=itr.next();
			System.out.println(itr.next());
		}
	}
}
