package CollectionFramework;
import java.util.*;
public class ArrayList1 {
	public static void main(String[] args) {
		//ArrayList is allowed heterogeneous data.
		//ArrayList size was auto grow and shrink. It is provide initial capacity 10. above 10 ---> currentCapacity * 3/2 + 1;
		//It is allowed duplicate values and null values.
		//In arrayList used data structure is Dynamic array.
		//It is best for inserting the data rear end as well as accessing, Time complexity is O(1).
		
		//Add methods
		ArrayList al1 = new ArrayList(); //You are already know the arrayList size, directly entered ArrayList(12);
		al1.add(10);
		al1.add(20);
		al1.add(30);
		al1.add(40);
		al1.add(50);
		System.out.println(al1);
		al1.add(2,100); //add value in the specific index and existing element is shift to one position
		System.out.println(al1);
		
		ArrayList al2 = new ArrayList();
		al2.add(61);
		al2.add(71);
		al2.add(81);
		System.out.println(al2);
		
		al1.addAll(al2);
		System.out.println(al1);
		al1.addAll(0,al2);
		System.out.println(al1);
		
		System.out.println(al1.get(4));
		al1.set(5, 1000); //set value in the specific index, but delete the existing element.
		System.out.println(al1);
		
		//retrieve
		System.out.println(al1.get(7));
		System.out.println(al1.indexOf(81)); //provide only initial index value
		System.out.println(al1.lastIndexOf(81));
		System.out.println(al1.contains(81));
		System.out.println(al1.containsAll(al2));
		System.out.println(al1.subList(4, 8));
		System.out.println(al1.size());
		al1.trimToSize(); //Delete the unnecessary memory
		System.out.println(al1.isEmpty());
		ArrayList b = (ArrayList)al1.clone();
		System.out.println(b);
		
		//remove
		al1.remove(2);
		al1.remove(Integer.valueOf(1000));
		System.out.println(al1);
		al1.removeAll(al2);	// Duplicates are removed
		System.out.println(al1);
		b.retainAll(al2); //Non duplicates are removed
		System.out.println(b);
		al2.clear(); //remove all elements
		System.out.println(al2);

	}
}
