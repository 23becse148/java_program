//Write a Java Program to find the area of a triangle.
import java.util.Scanner;
public class Triangle{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Double base=sc.nextDouble();
        Double hieght=sc.nextDouble();
        Double area=0.5*base*hieght;
        System.out.print(area);
    }
}