package demo1;

public class First50Prime {
	public static boolean isPrime(int num) {
		if(num<2)return false;
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num%i==0)return false;
		}
		return true;
	}

	public static void main(String[] args) {
		int count =0;
		int number=2;
		System.out.println("first 50 prime number are");
		while(count<50) {
			if(isPrime(number)) {
				System.out.println(number+" ");
				count++;
			}
			number++;
			
		}
	}

}
