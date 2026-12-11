package day2;

import java.util.Arrays;

public class problem_programs {
	public static void main(String[] args) {
		int[] arr = {8,3,5,3,9,3};
		int c = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]==3) {
				c++;
			}
		}
		long c_b = Arrays.stream(arr).filter(j -> j==3).count();
		System.out.println(c+ " "+ c_b);
		
		
		int[] a = {1,2,3,4,5};
		for (int i=0; i<a.length/2;i++) {
			int l=i,r=a.length-1-i;
			a[l]=a[l]+a[r];
			a[r]=a[l]-a[r];
			a[l]=a[l]-a[r];
		}
		System.out.println(Arrays.toString(a));
		
		
		String s = "racecar";
		char[] s_a = s.toCharArray();
		int i;
		for (i = 0; i<s_a.length/2; i++) {
			int l=i,r=s_a.length-1-i;
			if (s_a[l] == s_a[r]) {
				continue;
			}
			else {
				System.out.println("Not Palindrome");
				i=0;
				break;
			}
		}
		if (i>0) {
			System.out.println("Palindrome");
		}
		
		
		
		int[] array = {1,1,2,2,3,4,5};
		int j = 0;
		for (int in = 0; in < array.length; in++) {
			if (j == 0 || array[in] != array[j - 1]) {
				array[j] = array[in];
				j++;
			}
		}
		System.out.println(Arrays.toString(Arrays.copyOf(array, j)));
		
		
		
	}
}
