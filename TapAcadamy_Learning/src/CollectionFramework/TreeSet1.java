package CollectionFramework;
import java.util.*;
public class TreeSet1 {
	public static void main(String[] args) {
		//TreeSet used data structure is Binary Search Tree.
		//Accessing TreeSet elements follows the In-Order Traversal method. LVR(Left-Value-Right);
		//It is provide the output sorted order.
		TreeSet ts = new TreeSet();
		ts.add(120);
		ts.add(60);
		ts.add(160);
		ts.add(30);
		ts.add(80);
		ts.add(140); 
		ts.add(160);
		System.out.println(ts);
	}
}
