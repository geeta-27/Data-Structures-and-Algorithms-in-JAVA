package merge;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {8,5,1,4,7,3,9,2,0,6};
		
		mergeSort(arr);
		for(int i : arr)
		{
			System.out.print(i+" ");
		}

	}

	private static void mergeSort(int[] arr) {
		int length=arr.length;
		if(length<=1) return;
		
		int middle=length/2;
		int leftarr[] = new int[middle];
		int rightarr[] = new int[length-middle];
		int i=0;
		int j=0;
		
		for(;i<length;i++)
		{
			if(i<middle)
			{
				leftarr[i]=arr[i];
			}
			else
			{
				rightarr[j]=arr[i];
				j++;
			}
		}
		mergeSort(leftarr);
		mergeSort(rightarr);
		merge(leftarr, rightarr, arr);
	}

	private static void merge(int[] leftarr, int[] rightarr, int[] arr) {
		int leftsize=arr.length/2;
		int rightsize=arr.length-leftsize;
		int i=0, l=0, r=0;
		while(l<leftsize && r<rightsize)
		{
			if(leftarr[l]<rightarr[r])
			{
				arr[i]=leftarr[l];
				i++;
				l++;
			}
			else
			{
				arr[i]=rightarr[r];
				i++;
				r++;
			}
		}
		while(l<leftsize)
		{
			arr[i]=leftarr[l];
			i++;
			l++;
		}
		while(r<rightsize)
		{
			arr[i]=rightarr[r];
			i++;
			r++;
		}
	}
}
