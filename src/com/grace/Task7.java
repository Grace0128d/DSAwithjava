package com.grace;

import java.util.Vector;

public class Task7 {

	public static void main(String[] args) {
		Vector<String> book = new Vector<String>();
		book.add("maths");
		book.add("science");
		book.add("social");
		System.out.println(book);
		book.add(0,"gk");
		
		System.out.println("after adding :"+ book);
	}

}
