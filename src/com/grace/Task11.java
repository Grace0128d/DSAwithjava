package com.grace;

import java.util.ArrayList;
import java.util.Collections;

public class Task11 {

	public static void main(String[] args) {
		ArrayList<String > students =new ArrayList<String>();
		students.add("arun");
		students.add("shreya");
		students.add("arya");
		students.add("sneha");
		students.add("grace");
		Collections.reverse(students);
		System.out.println(students);

	}

}
