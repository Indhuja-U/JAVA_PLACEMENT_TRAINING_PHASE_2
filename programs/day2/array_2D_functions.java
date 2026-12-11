package day2;

import java.util.Arrays;

public class array_2D_functions {
	public static void main(String[] args) {
		int[][] a1 = {{10,20},{30,40}};
		System.out.println(Arrays.deepToString(a1));
		int[][] arr1 = {{10,20},{30,40}};
		int[][] arr2 = {{10,20},{30,45}};
		System.out.println(Arrays.deepEquals(arr1,arr2));
	}
}
