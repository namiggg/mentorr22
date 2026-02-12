package TaskSB4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String number = sc.nextLine();
        StringBuilder sb = new StringBuilder(number);
        for(int i = 0;i<sb.length()-4;i++){
            sb.setCharAt(i,'*');
        }
        System.out.println(sb);

    }
}
