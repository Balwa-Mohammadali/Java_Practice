import java.util.*;
public class practice_switch_case 
{
    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);

    byte m1,m2,m3;

    System.out.println("enter your marks of maths:");
        m1 = sc.nextByte();
    System.out.println("enter your marks of chemistry:");
         m2 = sc.nextByte();
    System.out.println("enter your marks of physics:");
         m3 = sc.nextByte();

    float avg = (m1+m2+m3)/3.0f;
    System.out.println("your avg is "+avg);

    if (avg>40 && m1>33 && m2>33 && m3>33) {
        System.out.println("you pass");   
    }
    else{
        System.out.println("you fail");
    }

}
}
