public sealed abstract class Clock permits Brasil, EUA {

    protected   int hour;

    protected  int minute;

    protected  int second;

    private String leftZero(int value){
        return value <9 ? "0" + value : String.valueOf(value);
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        if ( hour >= 24){
            this.hour = 24;
            return;
        }
        this.hour = hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
         if ( minute >= 59){
            this.minute = 59;
            return;
        }
        this.minute = minute;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
         if ( second >= 59){
            this.second = 59;
            return;
        }
        this.second = second;
    } 

    public String getTime(){
       
        return leftZero(hour) + ":" + leftZero(minute) + ":" + leftZero(second);
    }

    abstract Clock convert (Clock clock);
}
