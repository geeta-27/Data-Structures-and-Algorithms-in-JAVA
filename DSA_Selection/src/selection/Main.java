package selection;
import java.util.Arrays;
public class Main {
	public static void main(String[] args) {
		int arr[]= {8,9,1,5,3,4,7,6,2};
		selectionSort(arr);
		for(int i : arr)
			System.out.print(i+"\t");
	}

	private static void selectionSort(int[] arr) {
		for(int i=0;i<arr.length-1;i++)
		{
			int min=i;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[min]>arr[j])
				{
					min=j;
				}
			}
			int temp=arr[i];
				arr[i]=arr[min];
				arr[min]=temp;
		}
	}

}
