// Codeforces: https://codeforces.com/contest/2305/F
// Problem: Tour Guides
// Submission: https://codeforces.com/contest/2305/submission/403472914
// Language: Java 21
// Submitted: 2026-12-24T15:08:47.000Z
// Rating: 1600
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int res = 0, len = 0, mn = Integer.MAX_VALUE;
            while (n-- > 0) {
                mn = Math.min(mn, s.nextInt());
                if (++len >= mn) {
                    res++;
                    len = 0;
                    mn = Integer.MAX_VALUE;
                }
            }
            System.out.println(res);
        }
    }
}
