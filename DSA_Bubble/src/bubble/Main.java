package bubble;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		int arr[]= {1,5,6,3,2,87,23,2,0};
//		
//		bubbleSort(arr);
//		for(int i : arr)
//		{
//			System.out.print(i+"\t");
//		}
//
//	}
//
//	private static void bubbleSort(int[] arr) {
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=0;j<arr.length-i-1;j++)
//			{
//				if(arr[j]>arr[j+1])
//				{
//					int temp=arr[j];
//						arr[j]=arr[j+1];
//						arr[j+1]=temp;
//				}
//			}
//		}
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]= new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		bubbleSort(arr);
		for(int i=0;i<n;i++)
		{
			System.out.println(i);
		}
	}

	private static int bubbleSort(int[] arr) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length-i-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		return 0;
	}

}
