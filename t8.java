import java.util.Scanner;
public class LexicoCmp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        int len = Math.min(a.length(), b.length());
        int flag = 0;
        for (int i = 0; i < len; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                if (a.charAt(i) < b.charAt(i)) {
                    System.out.println("\"" + a + "\" comes before \"" + b + "\"");
                } else {
                    System.out.println("\"" + b + "\" comes before \"" + a + "\"");
                }
                flag = 1;
                break;
            }
        }
        if (flag == 0) {
            if (a.length() == b.length()) {
                System.out.println("Both strings are equal");
            } else if (a.length() < b.length()) {
                System.out.println("\"" + a + "\" comes before \"" + b + "\"");
            } else {
                System.out.println("\"" + b + "\" comes before \"" + a + "\"");
            }
        }
        sc.close();
    }
}
