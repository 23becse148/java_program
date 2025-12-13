import java.util.Scanner;//Write a Java Program to find the area of a square.
public class Square{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Double lenght=sc.nextDouble();
        //Double width=sc.nextDouble();
        Double area=lenght*lenght;
        System.out.print(area);
    }
}