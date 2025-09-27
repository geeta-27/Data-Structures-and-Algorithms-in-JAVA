package binary;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
//		int arr[] = new int[100];
//		int target=12;
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			arr[i]=i;
//	    }
//	    int index = Arrays.binarySearch(arr, target);
//		if(index!=-1)
//		{
//			System.out.println("Element found at index :"+target);
//		}
//		else
//		{
//			System.out.println("Element found");
//		}
		
		
		
		//OR
		
		
		
		int arr[]=new int[10000000];
		int target=9876000;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=i;
		}
		int index = binarySearch(arr, target);
		if(index==1)
		{
			System.out.println("Element found at :"+target+" INDEX "+index);
		}
		else
		{
			System.out.println("Element not found : "+target+" INDEX "+index);
		}
	}

	private static int binarySearch(int arr[], int target) 
	{
		int low=0;
		int high=arr.length-1;
		while(low<=high) 
		{
			int mid = (low+high)/2;
			int value=arr[mid];
			System.out.println("Middle : "+value);
			if(value<target)
				low=mid+1;
			else if(value>target)
				high=mid-1;
			else
				return 1;
		}
		return -1;
	}
}
