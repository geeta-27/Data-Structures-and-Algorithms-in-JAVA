package linear;
import java.util.Arrays;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) 
	{
//		int arr[]= {9,1,2,3,98,78,67,27,4};
//		int index=linearSearch(arr,78);
//		
//		if(index!=-1)
//		{
//			System.out.println("Element found at index :"+index);
//		}
//		else if(index==-1)
//		{
//			System.out.println("Element not found");
//		}
//	}
//
//	private static int linearSearch(int[] arr, int value) 
//	{
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]==value)
//			{
//				return i;
//			}
//		}
//		return -1;
//	}
//		<!---------------------------------------------------------------------->
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int element : arr) 
		{
			System.out.print(element+" ");
		}
		int index=linearSearch(arr,n);
		if(index!=-1)
		{
			System.out.println("\nElement found at :"+index);
		}
		else if(index==-1)
		{
			System.out.println("Element not found");
		}
	}

	private static int linearSearch(int[] arr, int n) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==n)
			{
				return i;
			}
		}
		return -1;
	}
}


