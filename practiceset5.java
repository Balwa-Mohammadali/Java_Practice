

public class practiceset5 {
    public static void main(String[] args) {
        int i,j;

        for(i=1;i<=5;i++){
            for(j=1;j<=i;j++){
                System.out.print("x");
            }
            System.out.println();
        }

        for(i=5;i>0;i--){
            for(j=0;j<i;j++){
                System.out.print("x");
            }
            System.out.println();
        }



        //sum of n number
        // int i=0;
        // int n=4;
        // int sum=0;
        // while(i<=n){
        //     sum=sum+i;
        //     i++;
        // }
        // System.out.println("sum="+sum);


        //sum of first n even number 
        // int i=0,sum=0;
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter a number");
        // int n=sc.nextInt();
        // while(i<n)
        // {
        //    sum=sum+(2*i);
        //     i++;
        // }
        // System.out.println("sum="+sum);


        //multilication table of n integer
        // int n=5;
        // int i,result;
        // for(i=1;i<=10;i++){
        //  result = n*i;
        //  System.out.printf("%d * %d = %d\n",n,i,result);
        // }


        // print table of 10 in reverse
        // int n=10;
        // int i,result;
        // for(i=10;i>=1;i--){
        //  result = n*i;
        //  System.out.printf("%d * %d = %d\n",n,i,result);
        // }


        // factorial of a given number
        // int n=8;
        // int i;
        // int fact=1;
        // for(i=n;i>0;i--)
        // {
        //     fact=fact*i;
        // }
        // System.out.printf("factorial of %d = %d",n,fact);


        // factorial using while loop
        // int n=5;
        // int i=n;
        // int fact=1;
        // while(i>0){
        //     fact=fact*i;
        //     i--;
        // }
        // System.out.printf("factorial of %d = %d",n,fact);


         //calculate sum of multilication table of 8 
        // int n=8;
        // int i,result;
        // int sum=0;
        // for(i=1;i<=10;i++){
        //  result = n*i;
        //  sum=sum+result;
        //  System.out.printf("%d * %d = %d\n",n,i,result);
         
        // }
        // System.out.printf("sum = %d",sum);

    }
}
