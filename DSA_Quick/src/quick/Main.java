package quick;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {8,2,4,6,7,1,0,9,5};
		
		quickSort(arr,0,arr.length-1);
		
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}

	private static void quickSort(int[] arr, int start, int end) {
		if(end <= start)
			return;
		
		int pivot = partition(arr, start, end);
		quickSort(arr, start, pivot-1);
		quickSort(arr,pivot+1,end);	
	}

	private static int partition(int[] arr, int start, int end) {
		// TODO Auto-generated method stub
		int pivot =arr[end];
		int i=start-1;
		for(int j=start;j<=end;j++)
		{
			if(arr[j]<pivot)
			{
				i++;
				int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
			}
		}
		i++;
		int temp=arr[i];
			arr[i]=arr[end];
			arr[end]=temp;
		return i;
	}

}
