package demo1;

public class LeapYearChecker {
	public static boolean isLeap(int year) {
		return (year%4==0)&&((year%100!=0)||(year%400==0));
	}

	public static void main(String[] args) {
		int year=2024;
		if(isLeap(year)) {
			System.out.println(year+" is leap year");
		}
		else {
			System.out.println(year+" is not leap year");
		}
	}

}
