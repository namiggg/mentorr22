package TaskS1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ad ve soyadinizi daxil edin:");
        String all = sc.nextLine();

        String[] sb = all.trim().split(" ");

        if(sb.length >= 2) {
            String name = sb[0].toUpperCase();
            String surname = sb[1].toLowerCase();
            System.out.println("ad-> " + name + " soyad-> " + surname);
        } else {
            System.out.println("yanlis daxiletme");
        }
    }
}
