package demo1;

public class StringToInteger {

	public static void main(String[] args) {
		String str="1234";
		try {
			int num=Integer.parseInt(str);
			System.out.println("Integer is: "+num);
		} catch (NumberFormatException e) {
			System.out.println("Invalid Input");
		}
	}

}
