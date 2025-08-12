package com.grace;

import java.util.ArrayList;
import java.util.Collections;

public class Task1 {

	public static void main(String[] args) {
		ArrayList<String> name = new ArrayList<String>();
		name.add("arya");
		name.add("sneha");
		name.add("shrav");
		name.add("yuvi");
		name.add("panash");
		Collections.shuffle(name);
		System.out.println(name);

	}

}
