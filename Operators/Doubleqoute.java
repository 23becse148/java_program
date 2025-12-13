import java.util.Scanner;//Write a Java Program to print two words in double quotes.
public class Doubleqoute{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String str=sc.next();
        String str1=sc.next();
        System.out.println("\""+str+" "+str1+"\"");
    }
}