package com.grace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleGraphs {

	public static void main(String[] args) {
		Map<String, List<String>> city = new HashMap<String, List<String>>();
		city.put("city a", Arrays.asList("city b","city c"));
		city.put("city b", Arrays.asList("city a","city d"));
		city.put("city c", Arrays.asList("city a"));
		city.put("city d", Arrays.asList("city b"));
		List<String> cities = new ArrayList<String>(city.keySet());
		for(int i = 0 ; i < cities.size();i++) {
			String c = cities.get(i);
			System.out.println(c+" is connected to "+ city.get(c));
		}

	}

}
