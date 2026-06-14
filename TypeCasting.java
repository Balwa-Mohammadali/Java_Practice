public class TypeCasting {
    public static void main(String[] args) {
        float a = 9/7f*6/2f;
        System.out.println(a);

        char grade = 'B';
        grade = (char)(grade + 8);
        System.out.println(grade);
        grade = (char)(grade - 8);
        System.out.println(grade);

    }
}
