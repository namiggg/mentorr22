package TaskS2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();
        if(email.endsWith("@gmail.com")){
            System.out.println("email daxilinde @gmail.com var");
        }
        else{
            System.out.println("email daxilinde @gmail.com yoxdur");
        }
        if(email.contains("@")){
            System.out.println("email daxilinde @ isaresi var");
        }
        else{
            System.out.println("email daxilinde @ isaresi yoxdur");
        }
        System.out.println("emailin uzunlugu -> "+email.length());
    }
}
