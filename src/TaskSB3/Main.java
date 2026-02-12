package TaskSB3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String level = sc.nextLine();
        String message = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        sb.append("["+level.toUpperCase()+"] -> "+message);
        System.out.println(sb);
    }
}
