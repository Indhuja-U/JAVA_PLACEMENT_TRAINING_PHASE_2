package day3;

import java.util.Stack;
import java.util.Arrays;

public class collections_stacks {
	public static void main(String[] args) {
		Stack<Integer> s = new Stack<>();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		System.out.println(s);
		
		s.pop();
		System.out.println(s);
		
		System.out.println(s.peek());
		
		System.out.println(s.size());
		
		System.out.println(s.contains(20));
		
		System.out.println(s.search(20));
		
		System.out.println(s);
		
		System.out.println(s.empty());
		
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		
		System.out.println(s);
		s.clear();
		System.out.println(s);

		System.out.println(s.isEmpty());
	}
}