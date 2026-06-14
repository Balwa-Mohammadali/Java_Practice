public class array {
    public static void main(String[] args) {
        
        // array is declared in 3 way

        //first type
        // int[] marks=new int[5];
        // marks[0]=40;
        // marks[1]=88;
        // marks[2]=77;

        //second type
        // int[] marks;
        // marks=new int[5];
        // marks[0]=40;
        // marks[1]=88;
        // marks[2]=77;

        //third type
        // int[] marks={55,77,87,90,67};
        // System.out.println(marks[4]);
        // System.out.println(marks.length);

        // float[] num={55.5f,77.6f,87.7f,90.3f,67.01f};
        // System.out.println(num[3]);
        // System.out.println(num.length);

        // String [] name = {"m.k","rishi","pratham","kuldeep","jay","arman"};
        // System.out.println(name[3]);
        // System.out.println(name.length);

        // int[] marks={55,77,87,90,67};
        // int i;
        // for(i=0;i<marks.length;i++)
        // {System.out.println(marks[i]);}

        //in reverse order
        // int j;
        // for(j=marks.length-1;j>=0;j--)
        // {System.out.println(marks[j]);}


        //for each loop
        int[] marks={55,77,87,90,67};
        for (int element : marks) {
            System.out.println(element);
        }
    }
}
