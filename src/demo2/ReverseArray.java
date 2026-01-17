package demo2;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr= {1,2,1,4,5};
		int left=0;
		int right=arr.length-1;
		while(left<right) {
			int temp=arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
			right--;
			left++;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]);
		}
	}

}
