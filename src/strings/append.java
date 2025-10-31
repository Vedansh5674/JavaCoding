package strings;

public class append {
    public static <ch> void main(String[] args) {
        StringBuilder s =new StringBuilder("abc");
        System.out.println(s);
        s.append(35);
        System.out.println(s);
        s.append("*");
        System.out.println(s);
      char [] ch = {'r','a','g'};
      s.append(ch);
        System.out.println(s);
        StringBuilder t = new StringBuilder("pqr");
        s.append(t);
        System.out.println(s);
    }
}
