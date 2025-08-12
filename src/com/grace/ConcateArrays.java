package com.grace;

public class ConcateArrays {

	public static void main(String[] args) {
		int[] a= {1,2,3,4};
		int[] b= {5,6,7,8};
		int[] merge =new int[ a.length+ b.length];
		for (int i =0;i<a.length;i++) {
			merge[i]=a[i];

		}
		for (int i=0;i<b.length;i++) {
			merge[i+a.length]= b[i];
		}
		for(int i=0;i<merge.length;i++) {
			
			System.out.println( merge[i]);
		}

	}

}
