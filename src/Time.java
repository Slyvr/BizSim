import java.util.Calendar;

public class Time {

	public int x;
	public int y;
	public int time;
	
	//parameterized constructor
	public Time(int time){
		this.time = time;
	}
	
	//getters and setters
	public int getTime(){
		return time;
	}
	
	public void calcTime(){
		x = Calendar.getInstance().get(Calendar.SECOND);
		while (true){
			y = Calendar.getInstance().get(Calendar.SECOND);
			if (y-x>=1) break;
			//if x is like 59 seconds, 59-1++ = stops until 59 second again (59-59=0)
			if (x-y>1) x=y;
		}
		time++;
	}
	
	public void setTime(int time){
		this.time = time;
	}
	
}
