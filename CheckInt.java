
import java.util.Scanner;

public class CheckInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number for checking that is int or not");
        boolean a =sc.hasNextInt();
        System.out.println(a);

        //increment decrement
        char x ='b';
        System.out.println(++x);


        sc.close();



    }
}
