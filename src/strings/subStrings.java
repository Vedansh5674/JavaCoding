package strings;

public class subStrings {
    public static void main(String[] args) {
        String s = "abcde";
//        System.out.println(s.substring(1));
//        System.out.println(s.substring(1,4));
//        System.out.println(s.substring(2,2));
//        System.out.println(s.substring(0,5));

        // prints all substrings
        for (int i = 0; i <s.length() ; i++) {
            int j;
            for (j = i + 1; j <=4; j++) {

            }
            System.out.println(s.substring(i, j) + " ");


        }
        System.out.println();
    }
}
