import java.util.*;
public class KmToMile {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter kilometer:");
        float a = sc.nextFloat();
        float mile = a*0.6214f;
        System.out.println("mile="+mile);
        sc.close(); 
    }
}
