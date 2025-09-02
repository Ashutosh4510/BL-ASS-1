import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String sen = in.nextLine();
        String[] parts = sen.split(" ");
        String longest = "";
        for (String p : parts) {
            if (p.length() > longest.length()) {
                longest = p;
            }
        }
        System.out.println("Longest word: " + longest);
        in.close();
    }
}
