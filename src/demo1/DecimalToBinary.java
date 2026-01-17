package demo1;

public class DecimalToBinary {
	public static String convertToBinary(int decimal) {
		return Integer.toBinaryString(decimal);
	}

	public static void main(String[] args) {
		int decimal=25;
		String binary=convertToBinary(decimal);
		System.out.println("Binary of "+decimal+" is "+binary);
	}

}
