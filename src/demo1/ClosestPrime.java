package demo1;

public class ClosestPrime {
	public static boolean isPrime(int num) {
		if(num<2)return false;
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num%i==0)return false;
		}
		return true;
	}
	
	public static int findClosestPrime(int num) {
		if(isPrime(num))return num;
		int lower=num-1;
		int higher=num+1;
		while(true) {
			if(isPrime(lower))return lower;
			if(isPrime(higher))return higher;
			lower--;
			higher++;
		}
	}

	public static void main(String[] args) {
		int num=30;
		System.out.println("Closest prime number is :");
		int result=findClosestPrime(num);
		System.out.println(result);
	}

}
