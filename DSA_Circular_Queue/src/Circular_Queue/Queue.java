package Circular_Queue;

public class Queue {
	int front=0;
	int rear=-1;
	int size=0;
	int[] arr=new int[4];
	
	public void enqueue(int data)
	{
		if(!isfull())
		{
		    rear=(rear+1)%4;
	    	arr[rear]=data;
		    size++;
		}
		else
		{
			System.out.println("Queue is full");
		}
	}
	public int dequeue()
	{
		if(!isEmpty())
		{
	    	int data=arr[front];
	    	front= (front+1)%4;
	    	size--;
    		return data;
		}
		else
		{
			throw new RuntimeException("Queue is empty");
		}
	}
	public int peek()
	{
		return arr[front];
	}
	public boolean isfull()
	{
		return size==4;
	}
	public boolean isEmpty()
	{
		return size==4;
	}
	public void display()
	{
		for(int i=front;i<size;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
