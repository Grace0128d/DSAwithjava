package com.grace;

import java.util.LinkedList;

public class Task13 {

	public static void main(String[] args) {
		LinkedList<String> fruits = new LinkedList<String>();
		fruits.add("apple");
		fruits.add("mango");
		fruits.add("cherry");
		fruits.add("pears");
		fruits.add("berry");
		fruits.add(0,"blueberry");
		fruits.add(6,"raspberry");
		System.out.println(fruits);
		

	}

}
