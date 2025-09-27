package insertion;

public class Main {
	public static void main(String[] args) {
		int arr[]= {9,5,2,7,8,1,2,0,3,4,6};
		insertionSort(arr);
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}

	private static void insertionSort(int[] arr) {
		for(int i=1;i<arr.length;i++)
		{
			int temp=arr[i];
			int j=i-1;
			{
				for(;j>=0 && arr[j]>temp;j--)
				{
					arr[j+1]=arr[j];
				}
				arr[j+1]=temp;
			}
		}
		
	}
}
