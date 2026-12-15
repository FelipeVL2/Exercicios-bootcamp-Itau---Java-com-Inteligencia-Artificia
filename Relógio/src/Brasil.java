public non-sealed class Brasil extends Clock {


    @Override
    Clock convert(Clock clock) {
        switch (clock) {
            case EUA eua->{
                this.second = eua.getSecond();
                this.minute = eua.getMinute();
                if((eua.getHour() == 12) && (eua.getPeriodIndicator().equals("PM"))){  // feito pelo professor: this.hour = (eua.getPeriodIndicator().equals("PM")) ? this.hour = eua.getHour() + 12 : this.hour = eua.getHour();
                    this.hour = 12;                                                                   
                }else if((eua.getHour() == 12) && (eua.getPeriodIndicator().equals("AM"))){           
                    this.hour = 0;
                }else if(eua.getPeriodIndicator().equals("PM")){
                    this.hour = eua.getHour() + 12;
                }else{
                    this.hour = eua.getHour();
                }
            }
               case Brasil brasil ->{
                this.second = brasil.getSecond();
                this.minute = brasil.getMinute();
                this.hour = brasil.getHour();
               }
        }
        return this;
    }

}
