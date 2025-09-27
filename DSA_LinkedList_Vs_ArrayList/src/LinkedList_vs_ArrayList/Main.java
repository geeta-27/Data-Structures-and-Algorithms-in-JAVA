package LinkedList_vs_ArrayList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> linkedlist=new LinkedList<>();
		ArrayList<Integer> arraylist=new ArrayList<>();
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the length: ");
		int length=sc.nextInt();
       long StartTime, EndTime, EcaplsedTime;
       for(int i=0;i<length;i++)
       {
    	   linkedlist.add(i);
    	   arraylist.add(i);
       }
       StartTime=System.nanoTime();
       
//       linkedlist.get(8);
//       linkedlist.get(66666);
       linkedlist.remove(90);
       
       EndTime=System.nanoTime();
       EcaplsedTime=EndTime-StartTime;
       
       System.out.println("LinkedList\t:"+EcaplsedTime+" ns");
       
       
       
       StartTime=System.nanoTime();
       
//       arraylist.get(8);
//       arraylist.get(66666);
       arraylist.remove(90);
       
       EndTime=System.nanoTime();
       EcaplsedTime=EndTime-StartTime;
       
       System.out.println("ArrayList\t:"+EcaplsedTime+" ns");
	}

}
