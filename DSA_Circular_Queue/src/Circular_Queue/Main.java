package Circular_Queue;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue queue=new Queue();
		
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		queue.enqueue(40);

		System.out.println(queue.dequeue());
		
//		queue.enqueue(90);
//		queue.enqueue(210);
//		
//		queue.display();

	}

}
