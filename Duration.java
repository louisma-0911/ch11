public class Duration {
	private int hours;
	private int minutes;
	private int seconds;
	
	public Duration (int hours, int minutes, int seconds) {
		setFromTotal(hours*3600 + minutes * 60 + seconds);
    }
    
    public Duration(int totalSeconds) {
		setFromTotal(totalSeconds);
	}
	
	private void setFromTotal (int total){
		hours = total / 3600;
		minutes = (total % 3600) / 60;
		seconds = total % 60;
	}
	
	public int getHours() { return hours; }
	public int getMinutes() { return minutes;}
	public int getSeconds() { return seconds;}
	
	public int getTotalSeconds () {
		return hours *3600 + minutes * 60 + seconds;
    }
}
