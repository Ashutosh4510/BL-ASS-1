import java.util.Scanner;

public class RemoveChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char rem = sc.nextLine().charAt(0);
        String res = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != rem) {
                res += str.charAt(i);
            }
        }
        System.out.println("Modified String: " + res);
        sc.close();
    }
}
