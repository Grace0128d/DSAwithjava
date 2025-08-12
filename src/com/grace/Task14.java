package com.grace;

import java.util.HashMap;

public class Task14 {

	public static void main(String[] args) {
		HashMap<String, Integer> info = new HashMap<String, Integer>();
		info.put("arya", 123);
		info.put("grace", 456);
		info.put("sneha", 678);
		info.put("shrav", 345);
		info.put("yuvi", 890);
		System.out.println(info);
		for(String employee : info.keySet()) {
			System.out.println("name: "+employee+" ,id: "+info.get(employee));
		}

	}

}
