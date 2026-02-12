package TaskSB5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("adinizi ve yaxsinizi daxil edin");
        String name = sc.nextLine();
        String age = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        sb.append("User: ");
        sb.append("<"+name+">");
        sb.append(" | ");
        sb.append("Age:");
        sb.append("<"+age+">");
        System.out.println(sb);
    }
}
