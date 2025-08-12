package com.grace;

import java.util.ArrayList;
import java.util.Collections;

public class SimpleArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(1);
		num.add(2);
		num.add(3);
		num.add(4);
		num.add(5);
		Collections.shuffle(num);
		System.out.println(num);
		System.out.println("size of the array is : "+num.size());
		

	}

}
