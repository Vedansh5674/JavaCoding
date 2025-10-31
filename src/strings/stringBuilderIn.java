package strings;

public class stringBuilderIn {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abc");
        System.out.println(sb.length());
        StringBuilder x = new StringBuilder(10);
        System.out.println(x.length());
        StringBuilder a = new StringBuilder();
        System.out.println(a.capacity());
    }
}
