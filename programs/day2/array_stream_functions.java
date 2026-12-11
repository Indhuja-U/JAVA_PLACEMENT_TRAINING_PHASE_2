package day2;

import java.util.Arrays;

public class array_stream_functions {
	public static void main(String[] args) {
		int[] a1 = {1,2,3,4,5};
		int sum = Arrays.stream(a1).sum();
		System.out.println(sum);
		int min = Arrays.stream(a1).min().orElse(0);
		System.out.println(min);
		int max = Arrays.stream(a1).max().orElse(0);
		System.out.println(max);
		double avg = Arrays.stream(a1).average().orElse(0);
		System.out.println(avg);
		int[] even = Arrays.stream(a1).filter(x -> x%2==0).toArray();
		System.out.println(Arrays.toString(even));
		long e_c = Arrays.stream(a1).filter(x -> x%2==0).count();
		System.out.println(e_c);
		long o_c = Arrays.stream(a1).filter(x -> x%2!=0).count();
		System.out.println(o_c);
	}
}
