// Codeforces: https://codeforces.com/contest/2296/A
// Problem: Arcade Lights
// Submission: https://codeforces.com/contest/2296/submission/401960012
// Language: Java 21
// Submitted: 2026-12-13T08:22:45.000Z
// Rating: 1800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            String a = sc.next();
            String b = sc.next();

            int flip = 0;   //invert the current light?
            int onesA = 0;
            int onesB = 0;

            for (int i = 0; i < n; i++) {
                int x = (a.charAt(i) - '0') ^ flip;
                int y = (b.charAt(i) - '0') ^ flip;

                onesA += x;
                onesB += y;

                // every S switch changes the inversion for the lights after it
                if (i < n - 1 && s.charAt(i) == 'S') {
                    flip ^= 1;
                }
            }

            System.out.println(onesA == onesB ? "YES" : "NO");
        }

        sc.close();
    }
}
