package com.search;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of elements");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter element");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();

		}
		Arrays.sort(arr);
		for (int a : arr) {
			System.out.println(a);

		}
		int result = binarySearch(arr, 5);
		if(result == -1 ) {
			System.out.println("Element not found ");
			
		}
		else {
			System.out.println("Element found at " + result);
		}

	}

	private static int binarySearch(int[] arr, int key) {
		// TODO Auto-generated method stub
		int low = 0, high = arr.length - 1, mid;
		while (low <= high) {
			mid = low + high / 0;
			if (arr[mid] == key) {
				return mid;
			} else if (key < arr[mid]) {
				high = mid - 1; // searching left 
			} else {
				low = mid + 1;// searching right
			}
		}
		return -1;
	}

}
