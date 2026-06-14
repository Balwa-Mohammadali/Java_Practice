import java.util.Random;
import java.util.Scanner;
public class StonePaperScissor {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc =new Scanner(System.in);
        int CompCoice=rand.nextInt(3);
        System.out.println("enter your choice between 0 to 2");
        int UserChoice=sc.nextInt(3);
        //0 means stone
        //1 means paper
        //2 means scissor

        if (CompCoice==0) {
            System.out.println("computer choice is stone");
        }
        else if(CompCoice==1){
            System.out.println("computer choice is paper-");   
        }
        else{
            System.out.println("computer choice is scissor");
        }


        if (UserChoice==0) {
            System.out.println("user choice is stone");
        }
        else if(UserChoice==1){
            System.out.println("user choice is paper-");   
        }
        else{
            System.out.println("user choice is scissor");
        }


        if (UserChoice==CompCoice) {
            System.out.println("match is tie");  
        }
        else if ((CompCoice==0 && UserChoice==2) || (CompCoice==1 && UserChoice==0) || (CompCoice==2 && UserChoice==1)) {
            System.out.println("computer win");
        }
        else if ((CompCoice==2 && UserChoice==0) || (CompCoice==0 && UserChoice==1) || (CompCoice==1 && UserChoice==2)) {
            System.out.println("user win");
        }
    }
}
