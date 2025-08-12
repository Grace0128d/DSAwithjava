package com.grace;

import java.util.Scanner;

public class SortingSearchDSA {
	
	static void bubblesort (int[]arr) {
		int n = arr.length;
		boolean swapped;
		for(int i = 0;i<n;i++) {
			swapped = false;
			for(int j = 0;j<n-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j+1]= temp;
					swapped = true;
					
				}
			}
			if (!swapped)break;
		}
		
	}
	static int LinearSearch(int[]arr,int key) {
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]==key) {
				return i;
			}
		}
		return -1;
	}
	static int binarySearch(int[]arr,int key) {
		int left = 0,right= arr.length -1;
		while(left<=right) {
			int mid= left = (right-left)/2;
			if(arr[mid]==key)
				return mid;
			else if (arr[mid]<key)
				left = mid+1;
			else
				right = mid-1;
		}
		return -1;
		
	}
	static void printArray(int[]arr) {
		for(int value:arr) {
			System.out.println(value + " ");
			
		}
		System.out.println();
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number of elements");
		int n = sc.nextInt();
		int []arr= new int[n];
		
		System.out.println("Enter Element");
		for(int i = 0;i<n;i++) {
			arr[i]= sc.nextInt();
		}
		System.out.println("Original Array");
		printArray(arr);
		bubblesort(arr);
		System.out.println("Sorted Array");
		printArray(arr);
		System.out.println("Enter Element to Search");
		int key = sc.nextInt();
		System.out.println("Linear Search");
		int linearIndex = LinearSearch(arr,key);
		if(linearIndex != -1){
			System.out.println("Found at Index" + linearIndex);
		}
		else {
			System.out.println("not Found");
			System.out.println("Binary Search");
			int binaryIndex = binarySearch(arr, key); 
			if(binaryIndex!=-1){
				System.out.println("found at index"+ binaryIndex);
				
			}
			else {
				System.out.println("not found");
			}
			sc.close();
		}
	}

}