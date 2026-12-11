package day2;

import java.util.Arrays;

public class array_copy {
	public static void main(String[] args) {
		int[] arr1 = {1,2,3};
		int[] arr2 = Arrays.copyOf(arr1,5);
		System.out.println(Arrays.toString(arr2));
		int[] a1 = {1,2,3,4,5};
		int[] a2 = Arrays.copyOfRange(a1,1,4);
		System.out.println(Arrays.toString(a2));
		int[] a = {1,2,3,4};
		int[] b = {0,0,0,0};
		System.arraycopy(a, 1, b, 1, 3);
		System.out.println(Arrays.toString(b));
		int[] array1 = {10, 20, 30};
        int[] array2 = array1.clone();
        array1[0] = 99;
        System.out.println(Arrays.toString(array1));
        System.out.println(Arrays.toString(array2));
	}
}
