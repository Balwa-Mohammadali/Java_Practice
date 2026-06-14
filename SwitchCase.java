import java.util.*;
public class SwitchCase {
    public static void main(String[] args) {
        System.out.println("enter your age");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        switch (age) {
            case 18:
                System.out.println("you are now muture");
                break;
            case 23:
                System.out.println("now you are capable for job");
            case 60:
                System.out.println("its time to retired");
            default:
                System.out.println("enjoy your life bro");
        }

        sc.close();
    }
}
