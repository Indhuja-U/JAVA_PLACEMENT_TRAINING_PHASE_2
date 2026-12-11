package day1;
import java.util.Arrays;
import java.util.Scanner;
public class array_fundamentals {
	public static void main(String[] args) {
		
		
		System.out.println("\nSIMPLE ARRAY DISPLAY");
		int[] nums= {10,20,30,40,50};
		for (int i=0;i<nums.length;i++) {
			System.out.print(nums[i]+" ");
		}
		
		
		System.out.println("\nREVERSE ARRAY");
		for (int i=0;i<nums.length;i++) {
			System.out.print(nums[nums.length-1-i]+" ");
		}
		
		
		System.out.println("\nARRAY TO_STRING");
		System.out.println(Arrays.toString(nums));
		
		
		System.out.println("\nFOR EACH LOOP");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		
		
		System.out.println("\nARRAY SUM");
		int sum = 0;
		for (int i : nums) {
			sum += i;
		}
		System.out.println("Sum = "+sum);
		
		
		System.out.println("\nARRAY LARGEST");
		int large = 0;
		for (int i = 0;i<nums.length;i++) {
			if (large<nums[i]) {
				large = nums[i];
			}
		}
		System.out.println("LARGEST = "+large);
		
		
		System.out.println("\nARRAY SMALLEST");
		int small = nums[0];
		for (int i = 0;i<nums.length;i++) {
			if (small>nums[i]) {
				small = nums[i];
			}
		}
		System.out.println("SMALLEST = "+small);
		
		
		System.out.println("\nODD AND EVEN COUNT");
		int[] num = {-1,-9,0,-5,2};
		System.out.println(Arrays.toString(num));
		int e_c = 0, o_c = 0;
		for (int i = 0;i<num.length;i++) {
			if (num[i]%2==0) {
				e_c++;
			}
			else {
				o_c++;
			}
		}
		System.out.println("EVEN = "+e_c);
		System.out.println("ODD = "+o_c);
		System.out.println("\nARRAY SQUARING");
		int[] input = {2,5,3,8,6,9};
		int[] output = new int[input.length];
		for (int i = 0; i < input.length; i++) {
			output[i]= input[i]*input[i];
		}
		System.out.println(Arrays.toString(output));
		
		
		System.out.println("\nARRAY USING INPUT");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			System.out.println("enter the "+ i+" element :");
			arr[i] = sc.nextInt();		
		}
		System.out.println(Arrays.toString(arr));
		double s = 0;
		System.out.println("\nARRAY AVERAGE");
		for (int i = 0; i<n;i++) {
			s+=arr[i]; 
		}
		double average = s/n;
		System.out.println("Average = "+ average);
		sc.close();
		
		
		System.out.println("\nPOS, ZERO AND NEG COUNT");
		int[] a = {-1,9,0,-5,0,2};
		System.out.println(Arrays.toString(a));
		int p_c = 0, n_c = 0, z_c=0;
		for (int i = 0;i<a.length;i++) {
			if (a[i]<0) {
				n_c++;
			}
			else if (a[i]>0) {
				p_c++;
			}
			else {
				z_c++;
			}
		}
		System.out.println("ZERO = "+z_c);
		System.out.println("POSITIVE = "+p_c);
		System.out.println("NEGATIVE = "+n_c);
		
		
		System.out.println("\nARRAY PRODUCT");
		System.out.println(Arrays.toString(nums));
		int product = 1;
		for (int i : nums) {
			product*= i;
		}
		System.out.println("product = "+product);
		
		
		
	}
}
