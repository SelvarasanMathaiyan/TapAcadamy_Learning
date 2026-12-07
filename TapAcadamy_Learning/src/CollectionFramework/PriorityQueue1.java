package CollectionFramework;
import java.util.*;
public class PriorityQueue1 {
	public static void main(String[] args) {
		//PriorityQueue used the data structure is Min-Heap.
		//The parent value is always lesser than child value.
		//Every parent has two children.
		PriorityQueue pq = new PriorityQueue();
		pq.add(120);
		pq.add(60);
		pq.add(160);
		pq.add(30);
		pq.add(80);
		pq.add(140);
		pq.add(180);
		System.out.println(pq);
	}
}
