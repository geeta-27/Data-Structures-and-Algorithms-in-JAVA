package Queues;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue queue=new Queue();
		
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(40);
		queue.enqueue(30);
		
		queue.dequeue();
		
		System.out.println(queue.peek());

		queue.display();
	}

}
