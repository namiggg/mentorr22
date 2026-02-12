package TaskSB2;

public class Main {
    public static void main(String[] args) {
        String a = "order-45A9B";
        StringBuilder sb = new StringBuilder(a);
        for(int i = 0; i<sb.length();i++){
            if(Character.isDigit(sb.charAt(i))){
                System.out.print(sb.charAt(i));
            }
        }
    }
}
