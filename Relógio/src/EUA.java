public non-sealed class EUA extends Clock {

    private String periodIndicator;


    public String getPeriodIndicator() {
        return periodIndicator;
    }
    
    public void setPM(){
        this.periodIndicator = "PM";
    }

    public void setAM(){
        this.periodIndicator = "AM";
    }

public void setHour(int hour) {
        setAM();
        if (( hour > 12) && (hour <= 23)){
            this.hour = 12;
            setPM();
            this.hour = hour - 12;
            return;
        }else if (hour >= 24){
        this.hour= 0;
        }else{
    this.hour = hour;
    }
  }  

    @Override
    Clock convert(Clock clock) {
        switch (clock) {
            case Brasil brasil ->{
                this.second = brasil.getSecond();
                this.minute = brasil.getMinute();
                if((brasil.getHour() == 12)){  // feito pelo professor: this.hour = (eua.getPeriodIndicator().equals("PM")) ? this.hour = eua.getHour() + 12 : this.hour = eua.getHour();
                    setPM();
                    this.hour = 12;                                                                   
                }else if((brasil.getHour() == 24)){      
                    setAM();     
                    this.hour = 0;
                }else if(brasil.getHour() > 12){
                    setPM();
                    this.hour = brasil.getHour() - 12;
                }else{
                    setAM();
                    this.hour = brasil.getHour();
                }
            }
               case EUA eua ->{
                this.second = eua.getSecond();
                this.minute = eua.getMinute();
                this.hour = eua.getHour();
               }
        }
        return this;
    }

    @Override
    public String toString() {
       return super.getTime() + this.periodIndicator;
    }

    

}

