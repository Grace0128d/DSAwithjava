package com.grace;

public class SimpleBubbleSort {

	public static void main(String[] args) {
		int[] num = {15,8,3,4,1,9};
		for (int i =0; i<num.length-1;i++) {
			for (int j=0;j<num.length-1;j++) {
				if(num[j]> num[j+1]) {
					int temp = num[j];
					num[j]=num[j+1];
					num[j+1]=temp;
				}
			}
		}
		System.out.println("sorted list : ");
		for (int n : num) {
			System.out.print(n +" ");
		}

	}

}
