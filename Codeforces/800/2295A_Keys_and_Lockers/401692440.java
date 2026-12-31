// Codeforces: https://codeforces.com/contest/2295/A
// Problem: Keys and Lockers
// Submission: https://codeforces.com/contest/2295/submission/401692440
// Language: Java 21
// Submitted: 2026-12-11T14:48:20.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int best = -1;

            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                if (a % 3 != 2) {
                    if (best == -1 || a < best) {
                        best = a;
                    }
                }
            }

            System.out.println(best);
        }
    }
}
