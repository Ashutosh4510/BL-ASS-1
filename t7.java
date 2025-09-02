import java.util.Scanner;

public class ToggleStr {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String txt = scn.nextLine();
        String out = "";
        for (int k = 0; k < txt.length(); k++) {
            char chh = txt.charAt(k);
            if (Character.isUpperCase(chh)) {
                out += Character.toLowerCase(chh);
            } else if (Character.isLowerCase(chh)) {
                out += Character.toUpperCase(chh);
            } else {
                out += chh;
            }
        }
        System.out.println("Output: " + out);
        scn.close();
    }
}
