package com.grace;

import java.util.Stack;

public class Task9 {

	public static void main(String[] args) {
		Stack<Integer> num = new Stack<Integer>();
		num.add(1);
		num.add(2);
		num.add(3);
		num.add(4);
		System.out.println(num);
		num.add(4,5);
		System.out.println("After adding : " +num);
		

	}

}
