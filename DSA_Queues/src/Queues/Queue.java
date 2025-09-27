package Queues;
import java.util.*;
public class Queue {
	Scanner sc=new Scanner(System.in);
	int length=sc.nextInt();
	int front=0;
	int rear=-1;
	int size=0;
	int[] arr=new int[length];
	
	public void enqueue(int data)
	{
		rear++;
		arr[rear]=data;
		size++;
	}
	public int dequeue()
	{
		return arr[front++];
		
//		OR
		
//		int data=arr[front];
//		front++;
//		return data;
	}
	public int peek()
	{
		return arr[front];
	}
	public void display()
	{
		for(int i=front;i<size;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
