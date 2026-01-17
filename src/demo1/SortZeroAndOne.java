package demo1;

public class SortZeroAndOne {
	public static void sortArray(int[] arr) {
		int left=0;
		int right=arr.length-1;
		while(left<right) {
			if(arr[left]==0) {
				left++;
			}
			else if(arr[right]==1) {
				right--;
			}
			else {
				int temp=arr[left];
				arr[left]=arr[right];
				arr[right]=temp;
				left++;
				right--;
			}
		}
	}

	public static void main(String[] args) {
		int arr[]= {1,0,1,0,1,0,1};
		sortArray(arr);
		System.out.println("Sorted array is: ");
		for(int num:arr) {
			System.out.print(num+" ");
		}
	}

}
