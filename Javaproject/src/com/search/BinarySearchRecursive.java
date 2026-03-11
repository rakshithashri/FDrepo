package com.search;
public static int binarySearchRecursive(int[] arr, int low, int high, int key) {


         if (low > high) {
             return -1; // not found
         }


         int mid = (low + high) / 2;


         if (arr[mid] == key) {
             return mid; // found
         } 
         else if (key < arr[mid]) {
             return binarySearchRecursive(arr, low, mid - 1, key); // left
         } 
         else {
             return binarySearchRecursive(arr, mid + 1, high, key); // right
         }
     }