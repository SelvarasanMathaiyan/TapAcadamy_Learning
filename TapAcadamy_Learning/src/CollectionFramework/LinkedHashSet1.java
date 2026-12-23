package CollectionFramework;
import java.util.*;
public class LinkedHashSet1 {
	public static void main(String[] args) {
		//It is child of HashSet, So all are same.
		//but, It is preserve the order of insertion(output based on user provide format).
		LinkedHashSet lhs = new LinkedHashSet();
		lhs.add(100);
		lhs.add(50);
		lhs.add(25);
		lhs.add(75);
		lhs.add(80);
		lhs.add(175);
		lhs.add(125);
		System.out.println(lhs);
	}
}
