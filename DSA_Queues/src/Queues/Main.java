package Queues;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> queue= new LinkedList<String>();
		
//		System.out.println(queue.isEmpty());
        queue.offer("Karen");
        queue.offer("Chad");
        queue.offer("Steve");
        queue.offer("Harlod");
        
//        queue.poll();
//        queue.poll();
//        queue.poll();
//        queue.poll();
//        queue.poll();
//        queue.element()
//        System.out.println(queue.isEmpty());
//        System.out.println(queue.contains("Harlod"));
        System.out.println(queue.size());
        System.out.println(queue);
	}

}
