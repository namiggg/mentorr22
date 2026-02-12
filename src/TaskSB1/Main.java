package TaskSB1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        StringBuilder sb = new StringBuilder(word);
        sb = sb.reverse();
        System.out.println(sb.toString());
    }
}
