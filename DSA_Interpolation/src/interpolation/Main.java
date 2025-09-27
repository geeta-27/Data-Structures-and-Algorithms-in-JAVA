package interpolation;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[] = new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]+" ");
		}
		int index=interpolationSearch(arr,8);
		if(index!=-1)
		{
			System.out.println("Element found at index:"+index);
		}
		else if(index== -1)
		{
			System.out.println("Element not found at index:"+index);
		}

	}

	private static int interpolationSearch(int[] arr, int value) {
		// TODO Auto-generated method stub
		int high =arr.length-1;
		int low=0;
		while(value>=arr[low] && value<=arr[high] && low<=high)
		{
			int probe =low+(high-low)*(value-arr[low])/(arr[high]-arr[low]);
			System.out.println("Probe"+probe);
			if(arr[probe]==value)
			{
				return probe;
			}
			else if(arr[probe]<value)
			{
				low=probe+1;
			}
			else
			{
				high=probe-1;
			}
		}
		return -1;
	}

}
