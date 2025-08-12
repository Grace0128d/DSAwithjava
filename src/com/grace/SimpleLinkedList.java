package com.grace;

import java.util.Collections;
import java.util.LinkedList;

public class SimpleLinkedList {

	public static void main(String[] args) {
		LinkedList<String> name = new LinkedList<String>();
		name.add("Grace");
		name.add("Sneha");
		name.add("Shrav");
		name.add("Arya");
		name.add("Varsh");
		Collections.shuffle(name);
		System.out.println(name);
		
		

	}

}
