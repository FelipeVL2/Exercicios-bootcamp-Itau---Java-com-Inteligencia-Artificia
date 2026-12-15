import java.time.LocalTime;
public class App {
    public static void main(String[] args)  {
        Clock brClock = new Brasil();
        brClock.setSecond(00);
        brClock.setMinute(00);;
        brClock.setHour(20);
        System.out.println("São "+ brClock.getTime());
        System.out.println("============");  
        System.out.println("São "+ new EUA().convert(brClock));

        System.out.println("====Horario Atual===="); 
        var now = LocalTime.now();
        brClock.setSecond(now.getSecond());
        brClock.setMinute(now.getMinute());
        brClock.setHour(now.getHour());
        System.out.println("São "+ LocalTime.now());
        System.out.println("============");  
        System.out.println("São "+ new EUA().convert(brClock));
    }
}
