import java.util.Scanner;//Write a Java Program to print two numbers with a tab space between them.
public class Tapspace{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.printf(a+"\t"+b);
    }
}
