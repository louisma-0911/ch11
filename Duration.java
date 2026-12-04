public class Duration {
    private int hours;
    private int minutes;  // always 0-59
    private int seconds;  // always 0-59

    public Duration(int hours, int minutes, int seconds) {
        setFromTotal(hours * 3600 + minutes * 60 + seconds);
    }

    public Duration(int totalSeconds) {
        setFromTotal(totalSeconds);
    }

    // Normalizes everything by rebuilding from a total number of seconds
    private void setFromTotal(int total) {
        hours = total / 3600;
        minutes = (total % 3600) / 60;
        seconds = total % 60;
    }

    public int getHours() { return hours; }
    public int getMinutes() { return minutes; }
    public int getSeconds() { return seconds; }

    public int getTotalSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
    }

    // Pure: does not change this or other
    public Duration add(Duration other) {
        return new Duration(getTotalSeconds() + other.getTotalSeconds());
    }

    // Mutator: changes this object
    public void increment(int secs) {
        setFromTotal(getTotalSeconds() + secs);
    }

    public boolean equals(Duration other) {
        return getTotalSeconds() == other.getTotalSeconds();
    }

    private static String twoDigits(int n) {
        if (n < 10) return "0" + n;
        return "" + n;
    }

    public String toString() {
        return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
    }
}