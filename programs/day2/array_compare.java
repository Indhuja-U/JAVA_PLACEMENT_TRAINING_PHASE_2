package day2;

import java.util.Arrays;

public class array_compare{
	public static void main(String[] args) {
		int[] arr1 = {1,2,3};
		int[] arr2 = {2,1,3};
		System.out.println(Arrays.equals(arr1,arr2));
		Arrays.sort(arr2);
		System.out.println(Arrays.equals(arr1,arr2));
		int[] a1 = {10,20};
		int[] a2 = {10,30};
		System.out.println(Arrays.compare(a1,a2));
		int[] a = {10, 15, 20};
		int[] b = {10, 15, 30};
		System.out.println(Arrays.mismatch(a, b));
	}
}
