import java.util.Scanner;//Write a Java Program to find the distance between two points.
public class Distance{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Double x1=sc.nextDouble();
        Double y1=sc.nextDouble();
        Double x2=sc.nextDouble();
        Double y2=sc.nextDouble();
        Double distance=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        System.out.print(distance);
    }
}