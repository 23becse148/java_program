import java.util.Scanner;//Write a Java Program to print your date of birth in the format DD/MM/YYYY
public class Date{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.printf("%02d/%02d/%04d",a,b,c);
    }
}



