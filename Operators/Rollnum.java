import java.util.Scanner;//Write a Java Program to print an integer with a plus sign (+) before it.
public class Rollnum{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int roll=sc.nextInt();
        String str=sc.next();
        System.out.println("ROLL NUMBER:"+roll+" "+"NAME:"+str);
    }
}