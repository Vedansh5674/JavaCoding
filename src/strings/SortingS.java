package strings;


import java.util.Arrays;

public class SortingS {
    public static void main(String[] args) {
        String s = "Vedansh";
        char[] ch = s.toCharArray();
        for(char ele: ch){
            System.out.println(ele);

        }
        System.out.println();
        Arrays.sort(ch);
        for(char ele: ch){
            System.out.println(ele);

        }
        System.out.println();

    }
}
