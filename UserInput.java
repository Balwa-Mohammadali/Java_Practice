import java.util.*;
public class UserInput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter a number");
        int a=sc.nextInt();
        System.out.println("enter a number");
        int b = sc.nextInt();
        int sum=a+b;
        System.out.println("sum="+sum);

        String name = sc.next();
        System.out.println("hello "+ name +" whats up");

        sc.close();

    }
}