import java.util.Scanner;

public class PalindromeChk {
    public static void main(String[] args) {
        Scanner rd = new Scanner(System.in);
        String wd = rd.nextLine();
        String rs = "";
        for (int j = wd.length() - 1; j >= 0; j--) {
            rs += wd.charAt(j);
        }
        if (wd.equals(rs)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
        rd.close();
    }
}
