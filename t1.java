import java.util.Scanner;

public class CountVC {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String txt = scn.nextLine().toLowerCase();
        int v = 0, c = 0;
        for (int k = 0; k < txt.length(); k++) {
            char chh = txt.charAt(k);
            if (Character.isLetter(chh)) {
                if ("aeiou".indexOf(chh) != -1) {
                    v++;
                } else {
                    c++;
                }
            }
        }
        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);
        scn.close();
    }
}
