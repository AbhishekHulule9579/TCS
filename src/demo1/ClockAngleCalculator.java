package demo1;

public class ClockAngleCalculator {
	public static double calculateAngle(int hour,int minute) {
		if(hour==12)hour=0;
		if(minute==60)minute=0;
		
		double hourAngle=0.5*(hour*60+minute);
		double minuteAngle=6*minute;
		double angle=Math.abs(hourAngle-minuteAngle);
		return Math.min(angle,360-angle);
		
	}

	public static void main(String[] args) {
		int hour=3;
		int minute=30;
		double angle=calculateAngle(hour,minute);
		System.out.println(angle);
	}

}
