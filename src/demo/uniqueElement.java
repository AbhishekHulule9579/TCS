package demo;

public class uniqueElement {

	public static void main(String[] args) {
		int arr[]= {1,2,3,1,2};
		int result=findUnique(arr);
		System.out.println("Unique element is "+result);
	}

	public static int findUnique(int arr[]) {
		int unique=0;
		for(int num:arr) {
			unique ^=num;
		}
		return unique;
	}
}
