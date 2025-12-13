import java.util.Scanner;// Write a Java Program to print a character in single quotes.
public class Singlequote{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        char ch=sc.next().charAt(0);
        System.out.print("'"+ch+"'");
    }
}