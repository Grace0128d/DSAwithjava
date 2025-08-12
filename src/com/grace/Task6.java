package com.grace;

import java.util.ArrayList;

public class Task6 {

	public static void main(String[] args) {
		ArrayList<String> city = new ArrayList<String>();
		city.add("surat");
		city.add("delhi");
		city.add("mumbai");
		city.add("pune");
		city.add("nanded");
		System.out.println(city);
		city.add(2,"nagpur");
		System.out.println("after inserting : "+ city);
	}

}
