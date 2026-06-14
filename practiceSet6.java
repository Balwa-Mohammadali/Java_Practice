public class practiceSet6 {
    public static void main(String[] args) {
        float []arr = {1.5f,2.5f,3.5f,4.5f,5.5f};
        float sum= 0f;
        // for(int i=0;i<arr.length;i++){
        //     sum=sum+arr[i];
        // }
        for(float element:arr)
        {
            sum=sum+element;
        }
        System.out.printf("sum = %f",sum);
    }
}
