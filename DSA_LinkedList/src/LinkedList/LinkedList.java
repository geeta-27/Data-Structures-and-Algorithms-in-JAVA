package LinkedList;
class Node{
	int data;
	Node next;

    public Node(int data)
    {
	    this.data=data;
	    next=null;
    }
}
public class LinkedList 
{
	Node head=null;
	
	public void insert(int data) //It will insert wherever I want....
	{
		Node newNode=new Node(data);
		Node Curr=head;
		if(head==null)
		{
			head=newNode;
		}
		else
		{
			while(Curr.next!=null)
			{
				Curr=Curr.next;
			}
			Curr.next=newNode;
		}
	}
	
	public void insertFirst(int data)
	{
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
	}
	public void delete(int data) //This will delete whereever I want....
	{
		Node Curr=head;
		while(Curr.next!=null && Curr.next.data!=data)
		{
			Curr=Curr.next;
		}
		if(Curr.next!=null)
		{
			Curr.next=Curr.next.next;
		}
		else if(head.data == data) 
		{
		        head = head.next;
		        return;
		}
	}
	public void sortList() //Swapping the variables....
	{
	    Node curr=head;
	    Node index=null;
	    int temp;
	    while(curr!=null) 
	    {
	        index=curr.next;
	        while(index!=null) 
	        {
	            if (curr.data>index.data) 
	            {
	                temp=curr.data;
	                curr.data=index.data;
	                index.data=temp;
	            }
	            index=index.next;
	        }
	        curr=curr.next;
	    }
	}
	public int countNodes() 
	{
	    int count = 0;
	    Node curr = head;
	    while (curr != null) 
	    {
	        count++;
	        curr = curr.next;
	    }
	    return count;
	}
	
	public int sumNodes() 
	{
	    int sum = 0;
	    Node curr = head;

	    while (curr != null) 
	    {
	        sum += curr.data;
	        curr = curr.next;
	    }

	    return sum;
	}
	public boolean search(int data) {
	    Node curr = head;
	    while (curr != null) 
	    {
	        if (curr.data == data) 
	        {
	            return true;
	        }
	        curr = curr.next;
	    }

	    return false; 
	}
	public void display()
	{
		Node Curr=head;
		while(Curr!=null)
		{
			System.out.print(Curr.data+" ");
			Curr=Curr.next;
		}
		System.out.println();
	}

}
