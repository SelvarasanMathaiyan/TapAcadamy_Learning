package CollectionFramework;
import java.util.*;
public class PriorityQueue1 {
	public static void main(String[] args) {
		//PriorityQueue represented as a balanced binary heap.
		//PriorityQueue used the data structure is Min-Heap.
		//Every parent has two children.
		//The parent value is always lesser than child value.
		//PriorityQuque default capacity 11. If need more capacity---> 2 * (n + 1).
		//Duplicates are allowed. Null is not allowed.
		//Heterogeneous data's are not allowed.
		//PriorityQuque only works for traversing loops enhanced for loop and iterator.
		PriorityQueue pq = new PriorityQueue();
		pq.add(120);
		pq.add(60);
		pq.add(180);
		pq.add(50);
		pq.add(80);
		pq.add(140);
		pq.add(180);
		System.out.println(pq);
	}
}
