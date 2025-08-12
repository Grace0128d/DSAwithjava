package com.grace;

import java.util.ArrayList;

public class Task10 {

	public static void main(String[] args) {
		ArrayList<String> mbl = new ArrayList<String>();
		mbl.add("redmi");
		mbl.add("realme");
		mbl.add("samsung");
		mbl.add("moto");
		System.out.println(mbl);
		mbl.add(2,"iphone");
		System.out.println("after adding : "+ mbl);

	}

}
