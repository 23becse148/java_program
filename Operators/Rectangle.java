//Write a Java Program to find the area of a rectangle.
import java.util.Scanner;
public class Rectangle{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Double lenght=sc.nextDouble();
        Double width=sc.nextDouble();
        Double area=lenght*width;
        System.out.print(area);
    }
}