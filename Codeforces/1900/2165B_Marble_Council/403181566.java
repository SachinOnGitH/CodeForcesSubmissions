// Codeforces: https://codeforces.com/contest/2165/B
// Problem: Marble Council
// Submission: https://codeforces.com/contest/2165/submission/403181566
// Language: Java 21
// Submitted: 2026-12-22T12:19:46.000Z
// Rating: 1900
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long MOD = 998244353L;
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] cnt = new int[n + 1];
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                cnt[a]++;
            }
            int mx = 0;
            int mxIdx = 0;
            long total = 1;
            for (int v = 1; v <= n; v++) {
                total = total * (1 + cnt[v]) % MOD;
                if (cnt[v] > mx) {
                    mx = cnt[v];
                    mxIdx = v;
                }
            }
            long[] dp = new long[mx];
            dp[0] = 1;
            for (int v = 1; v <= n; v++) {
                if (v == mxIdx || cnt[v] == 0) continue;
                int c = cnt[v];
                for (int s = mx - 1; s >= c; s--) {
                    dp[s] = (dp[s] + c * dp[s - c]) % MOD;
                }
            }
            long bad = 0;
            for (int s = 0; s < mx; s++) {
                bad = (bad + dp[s]) % MOD;
            }
            System.out.println((total - bad + MOD) % MOD);
        }
    }
}
