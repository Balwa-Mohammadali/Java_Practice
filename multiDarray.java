public class multiDarray {
    public static void main(String[] args) {
        
        int [][] flats;
        flats = new int[2][3];
        flats[0][0]=101; //
        flats[0][1]=102; //    c1  c2  c3
        flats[0][2]=103; // r1 101 102 103
        flats[1][0]=201; // r2 201 202 203
        flats[1][1]=202; //
        flats[1][2]=203; //

        //another method for declaring 2D array
        // int [][] flats={{101 , 102, 103},
        //                 {201 , 202 , 203}};

        int i,j;
        for(i=0;i<flats.length;i++)
        {
            for(j=0;j<flats[i].length;j++)
            {
                System.out.print(flats[i][j]+"\t");
            }
            System.out.println("\n");
        }
    }
}
