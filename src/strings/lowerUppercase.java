package strings;

public class lowerUppercase {
    public static void main(String[] args) {
        String s = "Vedansh Sahu Is 20 Years Old";
     //   System.out.println(s.toLowerCase());
       s = s.toLowerCase();
        System.out.println(s);
        System.out.println(s.toUpperCase());


        String a = "abc";
        String b = "xyz";
        // a.concat(b); -> nothing
        System.out.println(a.concat(b));
        System.out.println(a);
        a = a.concat(b);
        System.out.println(a);


    }
}
