import java.util.Scanner;

public class ReverseStr {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String st = inp.nextLine();
        String rev = "";
        for (int i = st.length() - 1; i >= 0; i--) {
            rev += st.charAt(i);
        }
        System.out.println("Reversed: " + rev);
        inp.close();
    }
}
