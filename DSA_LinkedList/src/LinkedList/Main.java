package LinkedList;

import java.util.LinkedList;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> link=new LinkedList<>();
//		
//		link.push(10);
//		link.push(20);
//		link.push(30);
//		link.push(40);
		
		
		link.offer(10);
		link.offer(20);
		link.offer(30);
		link.offer(40);
//		link.poll();
		
		link.add(2, 4);
		link.remove(2);
		
		System.out.println(link.indexOf(20));
		System.out.println(link.peekLast());
		System.out.println(link.peekFirst());
		
		link.addFirst(2090);
		link.addLast(89);
		
		int First=link.removeFirst();
		int Last=link.removeLast();
		System.out.println(link);

	}

}
