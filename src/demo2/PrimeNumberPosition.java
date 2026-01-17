package demo2;

public class PrimeNumberPosition {

	public static void main(String[] args) {
		int arr[]= {10,3,5,8,13,17,20};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			if(isPrime(arr[i])) {
				sum +=i;
			}
		}
		System.out.println("Sum of indices where array value is prime is"+sum);
	}
	static boolean isPrime(int n) {
		if(n<=1)return false;
		for(int i=2;i*i<=n;i++) {
			if(n%i==0)return false;
		}
		return true;
	}

}
