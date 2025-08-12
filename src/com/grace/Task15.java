package com.grace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task15 {

	public static void main(String[] args) {
		Map<String, List<String>> city = new HashMap<String, List<String>>();
		city.put("Pune", Arrays.asList("Mumbai","Delhi"));
		city.put("Mumbai", Arrays.asList("Pune","Kolkata"));
		city.put("Delhi", Arrays.asList("Pune"));
		city.put("Kolkata", Arrays.asList("Mumbai"));
		List<String> cities = new ArrayList<String>(city.keySet());
		for(int i = 0 ; i < cities.size();i++) {
			String c = cities.get(i);
			System.out.println(c+" is connected to "+ city.get(c));
		}

	}

}
