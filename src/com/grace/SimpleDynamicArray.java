package com.grace;

import java.util.ArrayList;
import java.util.Collections;

public class SimpleDynamicArray {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		Collections.shuffle(num);
		System.out.println("size of the array : " + num.size());
		System.out.println(num);
		

	}

}
