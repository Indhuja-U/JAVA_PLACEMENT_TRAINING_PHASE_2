package day3;

import java.util.*;

public class collections_hashsets {
	public static void main(String[] args) {
		HashSet<Integer> h1 = new HashSet<>();
		HashSet<Integer> h2 = new HashSet<>();
		h1.add(10);
		h1.add(20);
		h1.add(30);
		h1.add(40);
		h2.add(11);
		h2.add(12);
		h2.add(13);
		h2.add(11);
		System.out.println(h1);
		System.out.println(h2);
		h1.addAll(h2);
		System.out.println(h1);
	}
}
