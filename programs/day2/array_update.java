package day2;

import java.util.Arrays;

public class array_update {
	public static void main(String[] args) {
		int[] arr = new int[4];
		Arrays.fill(arr, 7);
		System.out.println(Arrays.toString(arr));
		int[] a = {10,20,30,40,50};
		Arrays.fill(a,1,4,0);
		System.out.println(Arrays.toString(a));
		int[] array = new int[4];
		Arrays.setAll(array,i->(i*2)+10);
		System.out.println(Arrays.toString(array));
	}
}
