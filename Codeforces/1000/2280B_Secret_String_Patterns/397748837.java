// Codeforces: https://codeforces.com/contest/2280/B
// Problem: Secret String Patterns
// Submission: https://codeforces.com/contest/2280/submission/397748837
// Language: Java 21
// Submitted: 2026-11-07T15:02:39.000Z
// Rating: 1000
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            System.out.println("? 1 " + n);
            System.out.flush();
            int ojaas = sc.nextInt();
            if (ojaas == -1) return;

            if (ojaas == 0 || ojaas == n) {
                System.out.println("! NO");
                System.out.flush();
                continue;
            }

            System.out.println("? 1 " + ojaas);
            System.out.flush();
            int ishhim = sc.nextInt();
            if (ishhim == -1) return;

            if (ishhim == ojaas) {
                System.out.println("! NO");
            } else {
                System.out.println("! YES");
            }
            System.out.flush();
        }
    }
}
//ojaas is my friends name and isshim is one of the memes between us lmao
