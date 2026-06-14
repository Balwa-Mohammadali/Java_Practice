
import java.util.Scanner;

public class percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a marks of 5 subject (out of 100 marks per subject)");

        int a = sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();

        int total=a+b+c+d+e;

        int percen=(total*100)/500;

        System.out.println(percen);

        sc.close();

    }
}
