package Stacks;

public class main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack stack=new Stack();
		stack.push(10);
		stack.push(20);
		stack.push(40);
		stack.push(30);
		stack.push(50);
		stack.push(280);
		
		System.out.println(stack.pop());
		System.out.println(stack.peek());
		System.out.println(stack.isempty());
		System.out.println(stack.isfull());
		stack.display();

	}

}
