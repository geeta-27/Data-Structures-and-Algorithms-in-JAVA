package Stacks;
import java.util.Scanner;
public class Stack {
	Scanner sc=new Scanner(System.in);
	int Size=sc.nextInt();
	int[] arr=new int[Size];
	int top=-1, length;
	public Stack()
	{
		length=arr.length;
	}
	public void push(int data)
	{
		if(top<length)
		{
		    arr[++top]=data;
		}
		else
		{
			System.out.println("Stack is overflow");
		}
	}
	public int pop()
	{
		return arr[top--];
	}
	public int peek()
	{
		return arr[top];
	}
	public int isempty()
	{
		if(top==-1)
		{
			return 1;
		}
		else
		{
			return 0;
		}
	}
	public int isfull()
	{
		if(top==length-1)
		{
			return 1;
		}
		else
		{
			return 0;
		}
	}
	public void display()
	{
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}

}
