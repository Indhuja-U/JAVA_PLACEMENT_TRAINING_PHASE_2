package day1;

import java.util.Arrays;

public class array_copy_types {
	public static void main(String[] args) {
		//array reference copy
		int[] a = {10,20,30};
		int[] b = a;
		a[0] = 100;
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		
		//array shallow copy
		int[][] arr1 = {{10,20},{30,40}};
		int[][] arr2 = arr1.clone();
		arr1[0][0] = 100;
		System.out.println(arr1[0][0]);
		System.out.println(arr2[0][0]);
		
		//array deep copy
		int[][] a1 = {{10, 20}, {30, 40}};
        int[][] a2 = new int[a1.length][];
        for (int i = 0; i < a1.length; i++) {
            a2[i] = a1[i].clone();
        }
        a1[0][0] = 100;
        System.out.println(Arrays.deepToString(a1));
        System.out.println(Arrays.deepToString(a2));
	}
}
