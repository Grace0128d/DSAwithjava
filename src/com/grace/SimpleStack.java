package com.grace;

import java.util.Collections;
import java.util.Stack;

public class SimpleStack {

	public static void main(String[] args) {
		Stack<Integer> num = new Stack<Integer>();
		num.add(1);
		num.add(2);
		num.add(5);
		num.add(6);
		num.add(4);
		Collections.sort(num);
		System.out.println(num);
	}

}
