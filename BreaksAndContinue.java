public class BreaksAndContinue {
    public static void main(String[] args) {
        // int i;
        // for (i=0;i<5;i++) {
        //     if (i==2) {
        //         System.out.println("the end");
        //         break;
        //     }
        //     System.out.println(i);
        //     System.out.println("mkbalwa");
        // }

        // int j=0;
        // do{
        //     if (j==2) {
        //         System.out.println("the end");
        //         break;
        //     }
        //     System.out.println(j);
        //     System.out.println("mkbalwa");
        //     j++;
        // }while(j<5);

        // int k;
        // for(k=0;k<5;k++){
            
        //     if (k==2) {
        //         System.out.println("the end");
        //         continue;
        //     }
        //         System.out.println(k);
        //         System.out.println("mkbalwa");
        // }

        int m=0;
        while (m<5) {
            if (m==2) {
                System.out.println("the end");
                m++;
                continue;
            }
                System.out.println(m);
                System.out.println("mkbalwa");
                m++;
                
        }
    }
}
