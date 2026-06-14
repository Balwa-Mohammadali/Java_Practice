public class StringMethod {
    public static void main(String[] args) {
        String a="Hello";
        System.out.println(a.length());
        System.out.println(a.toLowerCase());
        System.out.println(a.toUpperCase());
        System.out.println(a.substring(2));
        System.out.println(a.substring(1, 3));
        System.out.println(a.replace('e', 'a'));
        System.out.println(a.startsWith("Hel"));
        System.out.println(a.endsWith("lo"));
        System.out.println(a.charAt(1));
        System.out.println(a.indexOf("l"));

        String c = "nanaPatekar";
        System.out.println(c.indexOf("a", 2));
        System.out.println(c.lastIndexOf("r"));
        System.out.println(c.lastIndexOf("Patekar",2));
        System.out.println(c.equals("nanaPatekar"));
        System.out.println(c.equalsIgnoreCase("NaNapatekar"));

        String b = "  hello buddy   ";
        System.out.println(b);
        System.out.println(b.trim());
        System.out.println(b.indexOf("   "));
        

    }
}
