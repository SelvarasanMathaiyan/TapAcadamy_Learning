package CollectionFramework;
import java.util.*;
public class ArrayDeque1 {
	public static void main(String[] args) {
		//ArrayDeque is stored elements in not index based, it is queue based. It is double ended queue.
		//It is insert and access only for rear end and front end only, not random location. Time complexity O(1). 
		//ArrayDeque default capacity is 16. If need more capacity --> currentCapacity * 2;
		//It is allowed heterogeneous data. 
		//It is allowed duplicate values.
		//It is not allowed null values.
		//ArrayDeque used data structure is re-sizable array(Dequeue).
		//ArrayDeque only works for traversing loops enhanced for loop and iterator.
		//ArrayDeque can create Stack and Queue.
		
		System.out.println("ArrayDeque works queue perspective: ");
		ArrayDeque ad  = new ArrayDeque();
		ad.add(10);
		ad.add(20);
		ad.add(30);
		ad.add(40);
		ad.add(50);
		
		System.out.println(ad);
		ad.add(60); //If it is add element last of queue and Manually add front end and rear end. Because it is double ended queue.
		ad.addFirst(70);
		ad.addLast(80);
		System.out.println(ad);
		
		System.out.println(ad.poll()); //If it is poll, front of element. Because First In First Out.
		System.out.println(ad);
		System.out.println(ad.pollFirst());
		System.out.println(ad.pollLast());
		
		//ArrayDeque - Stack
		System.out.println("ArrayDeque works stack perspective: ");
		
		ArrayDeque ad1  = new ArrayDeque();
		ad1.push(100);
		ad1.push(200);
		ad1.push(300);
		ad1.push(400);
		ad1.push(500);
		System.out.println(ad1);
		System.out.println(ad1.pop());
		System.out.println(ad1);
		System.out.println(ad1.pop());
		System.out.println(ad1);
		System.out.println(ad1.pop());
		System.out.println(ad1);
		System.out.println(ad1.pop());
		System.out.println(ad1);
		System.out.println(ad1.pop());
		System.out.println(ad1);
	}
}
