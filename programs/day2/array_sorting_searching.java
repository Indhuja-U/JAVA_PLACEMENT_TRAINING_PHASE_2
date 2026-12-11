package day2;

import java.util.Arrays;

public class array_sorting_searching{
	public static void main(String[] args) {	
		int[] arr = {30,20,10,40};
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		int[] a = {50,30,10,40,20};
		Arrays.sort(a,1,4);
		System.out.println(Arrays.toString(a));
		int[] arr1 = {10,20,30,40,50};
		int index = Arrays.binarySearch(arr1, 20);
		System.out.println("element in index " + index);
	}
}
