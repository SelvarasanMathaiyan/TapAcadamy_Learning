package CollectionFramework;
import java.util.*;
public class TreeSet1 {
	public static void main(String[] args) {
		
		//TreeSet used data structure is Self Balanced Binary Search Tree (or) Red-Black Tree.
		//Accessing TreeSet elements follows the In-Order Traversal method. LVR(Left-Value-Right).
		//It is provide the output sorted order.
		//Duplicates and Null values are not allowed.
		//Heterogeneous data's are not allowed.
		//TreeSet default capacity is 0.
		//TreeSet only works for traversing loops enhanced for loop and iterator.
		
		TreeSet ts = new TreeSet();
		ts.add(120);
		ts.add(60);
		ts.add(160);
		ts.add(30);
		ts.add(80);
		ts.add(140);
		ts.add(160);
		
		System.out.println(ts);
		System.out.println(ts.ceiling(140)); //exact value is there, provide the exact value or immediate higher value.
		System.out.println(ts.floor(80)); //exact value is there, provide the exact value or immediate lower value.
		
		System.out.println(ts.higher(140)); //It is provide only immediate higher value.
		System.out.println(ts.lower(80)); //It is provide only immediate lower value.
		
		System.out.println(ts.headSet(120)); //Inside value is exclusive.
		System.out.println(ts.tailSet(80)); //Inside value is inclusive.
		System.out.println(ts.subSet(60, 140)); //Inclusive, Exclusive
	}
}
