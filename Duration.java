public class Duration {

private int hours;
private int minutes;
private int seconds;

  public Duration(int hours, int minutes, int seconds) {
        int totalSeconds = hours * 3600 + minutes * 60 + seconds;
        this.hours = totalSeconds / 3600;
        this.minutes = totalSeconds % 3600 / 60;
        this.seconds = totalSeconds % 3600 % 60;
// this. refers to the current object's instance variable
// Use when a parameter has the same name as an instance variable
// Without this., Java accesses the parameter instead
  }
  
  public Duration(int totalSeconds) {
        hours = totalSeconds / 3600;
        minutes = totalSeconds % 3600 / 60;
        seconds = totalSeconds % 3600 % 60;
  }
  
  public int getHours() {
      return hours;
  }
  
  public int getMinutes() { 
      return minutes;
  }
  
  public int getSeconds() {
      return seconds;
  }
  
  public int getTotalSeconds() {
      return hours * 3600 + minutes * 60 + seconds;
  }
  
  public Duration add(Duration other) {
        int totalSeconds = getTotalSeconds() + other.getTotalSeconds();
         Duration result  = new Duration(totalSeconds);
        return result;
    }
    
    public void increment(int secs) {
    int totalSeconds = getTotalSeconds() + secs;
     hours = totalSeconds / 3600;
        minutes = totalSeconds % 3600 / 60;
        seconds = totalSeconds % 3600 % 60;
    }
    
   public boolean equals(Duration other) {
       if (getTotalSeconds() == other.getTotalSeconds()) {
           return true;
       } else {
           return false;
       }
   }

public String toString() {
     return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
 }
 
 private static String twoDigits(int n) {//helper
     if (n < 10) {
         return "0" + n;
     } else {
         return "" + n; //empty String "" converts the integer into a String through concatenation
     }
 }
}

