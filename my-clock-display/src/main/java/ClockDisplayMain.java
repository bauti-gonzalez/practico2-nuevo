public class ClockDisplayMain {
    public static void main (String[] args){
        ClockDisplay clock = new ClockDisplay(13,30,20); 
        System.out.println(clock.getTime());
        clock.timeTick();
        System.out.println(clock.getTime());
        clock.setTime(00, 30,30);
        System.out.println(clock.getTime());
    }
}
