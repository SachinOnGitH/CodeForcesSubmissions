// Codeforces: https://codeforces.com/contest/1918/D
// Problem: Blocking Elements
// Submission: https://codeforces.com/contest/1918/submission/403519709
// Language: Java 21
// Submitted: 2026-12-24T16:36:49.000Z
// Rating: 1900
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt();
            long[] a = new long[n + 2], p = new long[n + 2], dp = new long[n + 2];
            for (int i = 1; i <= n + 1; i++) {
                if (i <= n) a[i] = sc.nextInt();
                p[i] = p[i - 1] + a[i];
            }
            int[] q = new int[n + 2];
            long l = 0, r = p[n];
            while (l < r) {
                long x = (l + r) / 2;
                int head = 0, tail = 1;
                for (int i = 1; i <= n + 1; i++) {
                    while (p[i - 1] - p[q[head]] > x) head++;
                    dp[i] = dp[q[head]] + a[i];
                    while (tail > head && dp[q[tail - 1]] >= dp[i]) tail--;
                    q[tail++] = i;
                }
                if (dp[n + 1] <= x) r = x;
                else l = x + 1;
            }
            System.out.println(l);
        }
    }
}
