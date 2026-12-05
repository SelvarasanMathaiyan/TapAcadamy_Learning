package CollectionFramework;
import java.util.*;
public class LinkedList1 {
	public static void main(String[] args) {
		//Linked list in RAM dispersed memory allocation.
		//Linked list allowed heterogeneous data.
		//Linked list allowed NULL and duplicates.
		//Linked list doesn't have default capacity - 0.
		//Linked uses data structure is Doubly Linked list. It means allow insert and access the data rear end and front end. Time complexity is both are O(1).
		//Linked List data stored memory location is called as Node. In 1 data can stored in node used three memory units. First - Previous node Address, Second - Stored value, Third - Next node address.
		//Linked List is used to create stack and queue.
		//Linked List worked for all traversing loops.
		//Linked List - Queue (First-In-First-Out), peek(), poll(), remove() all retrieve methods use, it is access the first element because this linked list data's stored in Queue based.
		
		System.out.println("Linked list works queue perspective: ");
		LinkedList ll = new LinkedList();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		System.out.println(ll);
		ll.add(100);
		ll.addFirst(60);
		ll.addLast(70);
		System.out.println(ll);
		
		//offer(), offerFirst(), offerLast() used for insert the element in linked list. same process was add() works, but it is before insert data check the RAM Memory is available or not. add() is not check RAM availability.
		ll.offer(200);
		ll.offerFirst(300);
		ll.offerLast(400);
		System.out.println(ll);
		
		//getFirst() and getLast() used for retrieve the data only.
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());
		
		//peekFirst() and peekLast methods retrieve the element only, cannot be removed.
		System.out.println(ll.peek());
		System.out.println(ll);
		System.out.println(ll.peekFirst());
		System.out.println(ll);
		System.out.println(ll.peekLast());
		System.out.println(ll);
		
		//poll(), pollFirst() and pollLast() used for retrieve the element and can be removed the element.
		System.out.println(ll.poll());
		System.out.println(ll);
		System.out.println(ll.pollFirst());
		System.out.println(ll);
		System.out.println(ll.pollLast());
		System.out.println(ll);
		
		//remove methods is used for remove the element.
		System.out.println(ll.remove());
		System.out.println(ll.remove(5));
		System.out.println(ll.removeFirst());
		System.out.println(ll.removeLast());
		System.out.println(ll);
		
		ll.clear();
		System.out.println(ll);
		System.out.println(ll.peek()); //peek() is used for, the linked list is empty it is provide the output was null, cannot through the exception.
		//System.out.println(ll.get(0)); //get() is used for, the linked list is empty through the exception.
		
		//LinkedList - Stack (Last-In-First-Out), Use push() and pop().
		System.out.println("Linked list works stack perspective: ");
		
		LinkedList ll1 = new LinkedList();
		
		ll1.push(100);
		ll1.push(200);
		ll1.push(300);
		ll1.push(400);
		ll1.push(500);
		System.out.println(ll1);
		System.out.println(ll1.pop());
		System.out.println(ll1);
		System.out.println(ll1.pop());
		System.out.println(ll1);
		System.out.println(ll1.pop());
		System.out.println(ll1);
		System.out.println(ll1.pop());
		System.out.println(ll1);
		System.out.println(ll1.pop());
		System.out.println(ll1);
		
	}
}
