package Priority_queue;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Queue<Double> queue = new PriorityQueue(Collections.reverseOrder());
		queue.offer(3.0);
		queue.offer(1.0);
		queue.offer(2.0);
		queue.offer(4.0);
		
//		for(Double i:queue)
//		{
//			System.out.println(i);
//		}

		while(!queue.isEmpty())
		{
			System.out.println(queue.poll());
		}
	}

}
