package com.grace;

public class SimpleMergeSort {
	static void merge(int[] arr, int mid , int right,int left) {
		int n1 = mid-left+1;
		int n2 = right-mid;
		int[] l = new int[n1];
		int[] r = new int[n2];
		for (int i=0;i<n1;i++) {
			l[i] =arr [left+i];
			
		}
		for(int j=0;j<n2;j++){
			r[j] = arr[mid +1+j];
		}
		int i = 0, j=0;
		int k = left;
		while(i<n1 && j<n2) {
			if(l[i] <=r[j]) {
				arr[k] = l[i];
				i++;
				
				
			}else {
				arr[k] = r[j];
				j++;
			}
			k++;
		}
		while(i<n1) {
			arr[k]=l[i];
			i++;
			k++;
		}
		while(j<n2) {
			arr[k]=r[j];
			j++;
			k++;
		}
				
}
	static void mergeSort(int [] arr,int left , int right) {
		if(left<right) {
			int mid = (left +right)/2;
			mergeSort(arr, left, mid);
			mergeSort(arr, mid+1,right);
			merge(arr, mid, right, left);
		}
	}
	public static void main(String[] args) {
		int [] num = {2,3,4,5,7,2,8,9,11};
		System.out.println("original array");
		for (int n : num){
		
			System.out.print( n + " ");
		}
		System.out.println();
		mergeSort(num, 0, num.length-1);
		System.out.println("Sorted Array");
		for(int n: num) {
			System.out.print(n+" ");
			
		}
		
		
		
		
	}

}
