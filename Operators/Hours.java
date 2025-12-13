import java.time.LocalTime;
import java.time.format.DateTimeFormatter;//Write a Java Program to print current time in the format HH:MM:SS.

public class Hours{
    public static void main(String[] args) {
        LocalTime time = LocalTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(time.format(format));
    }
}