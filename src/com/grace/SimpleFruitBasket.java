package com.grace;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class SimpleFruitBasket {

	public static void main(String[] args) {
		Scanner sd = new Scanner(System.in);
		HashSet<String> name = new HashSet<String>();
		LinkedList<String> list = new LinkedList<String>();
		
		System.out.println("enter fruit 5 names :");
		for(int i=1;i<=5;++i) {
			String fruit = sd.nextLine();
			if(!name.contains(fruit)) {
				name.contains(fruit);
				list.add(fruit);
			}
			
		}
		System.out.println("fruits in basket" + list);
		System.out.println("fruits in count" + list.size()
		);
		
		
		
	}

}
