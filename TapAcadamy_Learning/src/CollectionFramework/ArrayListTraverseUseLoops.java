package CollectionFramework;
import java.util.*;
public class ArrayListTraverseUseLoops {
	public static void main(String[] args) {
		// Traverse location in ArrayList use Loops,
		// 1. for( ; ; ) - Traditional for loop
		// 2. for( : ) - Enhanced for loop
		// 3. Iterator
		// 4. listIterator
		
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		//1. Traditional for loop
		
		for(int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i));
		}
		
		//2. for( : ) - Enhanced for loop
		
		for(Object a : al) {
			System.out.println(a);
		}
		
		//3. Iterator - It is move only forward direction
		
		Iterator cursor = al.iterator();
		while(cursor.hasNext()) {
			System.out.println(cursor.next());
		}
		
		//4. listIterator - It is move forward & backward direction. forward direction is same for iterator. 
		
		ListIterator cursor1 = al.listIterator(al.size());
		while(cursor1.hasPrevious()) {
			System.out.println(cursor1.previous());
		}
	
	}
}
