package day3;

import java.util.LinkedList;
import java.util.Arrays;

public class collections_linkedlist {
	public static void main(String[] args) {
		LinkedList<Integer> a = new LinkedList<>();
		LinkedList<Integer> b = new LinkedList<>();
		System.out.println("\nADDING ELEMENT IN THE END");
		a.add(10);
		a.add(20);
		System.out.println(a);
		System.out.println(a.add(25));
		
		System.out.println("\nADDING ELEMENT IN AN INDEX");
		a.add(1, 15);
		System.out.println(a);
		
		System.out.println("\nPICKING AN ELEMENT FROM THE LINKEDLIST");
		int g = a.get(0);
		System.out.println(g);
		
		System.out.println("\nSETTING ELEMENT IN THE END");
		a.set(0, 5);
		System.out.println(a);
		
		System.out.println("\nREMOVING ELEMENT IN THE LINKEDLIST");
		a.remove(2);				//INDEX
		a.remove(Integer.valueOf(25));			//ELEMENT
		System.out.println(a);
		
		System.out.println("\nCHECKING ELEMENT IN THE LINKEDLIST");
		System.out.println(a.contains(15));//CHECKS LINKEDLIST AND RETURNS BOOLEAN
		System.out.println(a.indexOf(15));//CHECKS LINKEDLIST AND RETURNS INDEX INTEGER
		
		System.out.println("\nRETAINING ELEMENT IN THE LINKEDLIST");
		a.retainAll(Arrays.asList(5));
		System.out.println(a);
		
		System.out.println("\nLAST ELEMENT IN THE ARRAYLIST");
		System.out.println(a.lastIndexOf(5));
		
		System.out.println("\nSIZE ELEMENT IN THE LINKEDLIST");
		System.out.println(a.size());
		
		System.out.println("\nCLEARING ELEMENT IN THE LINKEDLIST");
		a.clear();
		System.out.println(a);

		System.out.println("\nCHECKING EMPTY IN THE LINKEDLIST");
		System.out.println(a.isEmpty());
		
		System.out.println("\nADDING MULTIPLE ELEMENTS IN THE LINKEDLIST");
		a.add(5);
		a.add(15);
		b.add(10);
		b.add(20);
		a.addAll(b);				//END ADD
		a.addAll(1,b);			// INDEX ADD
		System.out.println(a);
		
		System.out.println("\nREMOVING MULTIPLE ELEMENTS IN THE LINKEDLIST");
		a.removeAll(Arrays.asList(10,20));
		System.out.println(a);
		
		System.out.println("\nSORTING MULTIPLE ELEMENTS IN THE LINKEDLIST");
		a.add(10);
		a.sort(null);
		System.out.println(a);
		
		System.out.println("\nREVERSING ELEMENTS IN THE LINKEDLIST");
		System.out.println(a.reversed());//DOES TEMPORARY REVERSING
		System.out.println(a);
		
		System.out.println("\nSELECTING FIRST ELEMENTS IN THE LINKEDLIST");
		System.out.println(a.getFirst());
		
		System.out.println("\nSELECTING LAST ELEMENTS IN THE LINKEDLIST");
		System.out.println(a.getLast());
		
		System.out.println("\nREMOVING FIRST ELEMENTS IN THE LINKEDLIST");
		System.out.println(a.removeFirst());
		
		System.out.println("\nREMOVING LAST ELEMENTS IN THE LINKEDLIST");
		System.out.println(a.removeLast());
		
		System.out.println("\nADDING FIRST ELEMENTS IN THE LINKEDLIST");
		a.addFirst(5);
		System.out.println(a);
		
		System.out.println("\nADDING LAST ELEMENTS IN THE LINKEDLIST");
		a.addLast(15);
		System.out.println(a);
	}
}
