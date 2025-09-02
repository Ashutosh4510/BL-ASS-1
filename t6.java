import java.util.Scanner;

public class SubstringCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mainStr = sc.nextLine();
        String subStr = sc.nextLine();
        int cnt = 0, idx = 0;
        while ((idx = mainStr.indexOf(subStr, idx)) != -1) {
            cnt++;
            idx += subStr.length();
        }
        System.out.println("Count: " + cnt);
        sc.close();
    }
}
