// Codeforces: https://codeforces.com/contest/2174/B
// Problem: Wishing Cards
// Submission: https://codeforces.com/contest/2174/submission/402733243
// Language: Java 21
// Submitted: 2026-12-18T17:51:28.000Z
// Rating: 1900
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] pm = new int[n + 2];
            for (int i = 1; i <= n; i++) {
                int a = sc.nextInt();
                pm[i] = Math.max(pm[i - 1], a);
            }
            int[] p = new int[k + 1];
            int idx = 1;
            for (int v = 1; v <= k; v++) {
                while (idx <= n && pm[idx] < v) idx++;
                p[v] = idx <= n ? idx : -1;
            }
            long[][] dp = new long[k + 1][k + 1];
            for (int v = 0; v <= k; v++) {
                for (int s = 0; s <= k; s++) {
                    dp[v][s] = -1;
                }
            }
            long ans = 0;
            for (int v = 1; v <= k; v++) {
                if (p[v] < 0) break;
                dp[v][v] = 0;
                for (int s = v + 1; s <= k; s++) {
                    long best = -1;
                    for (int u = 1; u < v && u <= s - v; u++) {
                        long prev = dp[u][s - v];
                        if (prev >= 0) {
                            long cand = prev + (long) u * (p[v] - p[u]);
                            if (cand > best) best = cand;
                        }
                    }
                    dp[v][s] = best;
                }
                for (int s = v; s <= k; s++) {
                    if (dp[v][s] >= 0) {
                        long total = dp[v][s] + (long) v * (n - p[v] + 1);
                        if (total > ans) ans = total;
                    }
                }
            }
            System.out.println(ans);
        }
    }
}
