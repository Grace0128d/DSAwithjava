package com.grace;

import java.util.Collections;
import java.util.Vector;

public class SimpleVectors {

	public static void main(String[] args) {
		Vector<String> name = new Vector<String>();
		name.add("arya");
		name.add("sneha");
		name.add("shrav");
		name.add("seema");
		name.add("rohit");
		Collections.shuffle(name);
		System.out.println(name);
		System.out.println(name.get(2));
		System.out.println(name.size());
		System.out.println(name.remove(3));
		System.out.println("after removing : "+ name);
	}

}
