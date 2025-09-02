import java.util.Scanner;

public class RemoveDup {
    public static void main(String[] args) {
        Scanner rr = new Scanner(System.in);
        String ss = rr.nextLine();
        String res = "";
        for (int i = 0; i < ss.length(); i++) {
            char cc = ss.charAt(i);
            if (res.indexOf(cc) == -1) {
                res += cc;
            }
        }
        System.out.println("Modified: " + res);
        rr.close();
    }
}
