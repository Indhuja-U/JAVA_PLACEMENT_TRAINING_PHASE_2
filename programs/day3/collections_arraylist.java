package day3;

import java.util.*;

public class collections_arraylist {
	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<>();
		ArrayList<Integer> b = new ArrayList<>();
		System.out.println("\nADDING ELEMENT IN THE END");
		a.add(10);
		a.add(20);
		System.out.println(a);
		System.out.println(a.add(25));
		
		System.out.println("\nADDING ELEMENT IN AN INDEX");
		a.add(1, 15);
		System.out.println(a);
		
		System.out.println("\nPICKING AN ELEMENT FROM THE ARRAYLIST");
		int g = a.get(0);
		System.out.println(g);
		
		System.out.println("\nSETTING ELEMENT IN THE END");
		a.set(0, 5);
		System.out.println(a);
		
		System.out.println("\nREMOVING ELEMENT IN THE ARRAYLIST");
		a.remove(2);				//INDEX
		a.remove(Integer.valueOf(25));			//ELEMENT
		System.out.println(a);
		
		System.out.println("\nCHECKING ELEMENT IN THE ARRAYLIST");
		System.out.println(a.contains(15));//CHECKS ARRAYLIST AND RETURNS BOOLEAN
		System.out.println(a.indexOf(15));//CHECKS ARRAYLIST AND RETURNS INDEX INTEGER
		
		System.out.println("\nRETAINING ELEMENT IN THE ARRAYLIST");
		a.retainAll(Arrays.asList(5));
		System.out.println(a);
		
		System.out.println("\nLAST ELEMENT IN THE ARRAYLIST");
		System.out.println(a.lastIndexOf(5));
		
		System.out.println("\nSIZE ELEMENT IN THE ARRAYLIST");
		System.out.println(a.size());
		
		System.out.println("\nCLEARING ELEMENT IN THE ARRAYLIST");
		a.clear();
		System.out.println(a);

		System.out.println("\nCHECKING EMPTY IN THE ARRAYLIST");
		System.out.println(a.isEmpty());
		
		System.out.println("\nADDING MULTIPLE ELEMENTS IN THE ARRAYLIST");
		a.add(5);
		a.add(15);
		b.add(10);
		b.add(20);
		a.addAll(b);				//END ADD
		a.addAll(1,b);			// INDEX ADD
		System.out.println(a);
		
		System.out.println("\nREMOVING MULTIPLE ELEMENTS IN THE ARRAYLIST");
		a.removeAll(Arrays.asList(10,20));
		System.out.println(a);
		
		System.out.println("\nSORTING MULTIPLE ELEMENTS IN THE ARRAYLIST");
		a.add(10);
		a.sort(null);
		System.out.println(a);
		
		System.out.println("\nREVERSING ELEMENTS IN THE ARRAYLIST");
		System.out.println(a.reversed());//DOES TEMPORARY REVERSING
		System.out.println(a);
	}
}
