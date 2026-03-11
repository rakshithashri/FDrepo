package com.search;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int flag = 0;
		int[] arr = {10,20,30,40,50};
		int target =30;
		for(int i = 0; i < arr.length; i ++) {
			if(arr[i] == target) 
				flag = 1;

		}
		if(flag ==0) {
			System.out.println("Element found");}
			else {
				System.out.println("NOt found");
			}

	}

}
