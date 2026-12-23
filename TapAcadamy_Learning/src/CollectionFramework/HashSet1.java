package CollectionFramework;
import java.util.*;
public class HashSet1 {
	public static void main(String[] args) {
		//HastSet used data structure is hashTable. used algorithm for hashFunction. These two components is called as a Hashing Techniques.
		//It is output decide based on the hashFunction.[sum(key)*10=index] it is assumption only. Original hashFunction is confidential, so any one was not know it.
		//Duplicates values are not allowed.
		//Null (Single value) is allowed
		//Heterogeneous data's are allowed.
		//TreeSet default capacity is 16. The capacity is complete almost 75%(12 location), the load factor was automatically double the capacity.
		//TreeSet only works for traversing loops enhanced for loop and iterator.
		//default capacity and load factor was changeable using the constructor.
		//It is not preserve the order of insertion.
		HashSet hs = new HashSet();
		hs.add(100);
		hs.add(50);
		hs.add(25);
		hs.add(75);
		hs.add(80);
		hs.add(175);
		hs.add(125);
		System.out.println(hs);
	}
}
