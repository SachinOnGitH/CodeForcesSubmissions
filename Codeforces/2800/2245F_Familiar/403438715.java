// Codeforces: https://codeforces.com/contest/2245/F
// Problem: Familiar?
// Submission: https://codeforces.com/contest/2245/submission/403438715
// Language: Java 21
// Submitted: 2026-12-24T11:32:19.000Z
// Rating: 2800
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long mod = 998244353;
        long[][] c = new long[501][501];
        for (int i = 0; i <= 500; i++) {
            c[i][0] = 1;
            for (int j = 1; j <= i; j++) c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % mod;
        }
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
            int total = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (a[i] > 0) total += a[i];
            }
            a[n] = -1;
            if (total > n) {
                System.out.println(0);
                continue;
            }
            long[][] f = new long[n + 1][n + 1];
            for (int m = 0; m <= n; m++) {
                if (a[m] == -1) {
                    f[m][m] = 1;
                    for (int l = m - 1; l >= 0; l--) {
                        for (int j = l; j < m; j++) {
                            f[l][m] = (f[l][m] + c[m - 1 - l][j - l] * f[l][j] % mod * f[j + 1][m]) % mod;
                        }
                    }
                } else {
                    long[] dp = new long[m + 1];
                    dp[m] = 1;
                    for (int k = 1; k <= a[m]; k++) {
                        long[] cur = new long[m + 1];
                        for (int l = 0; l < m; l++) {
                            for (int j = l; j < m; j++) {
                                cur[l] = (cur[l] + c[m - 1 - l][j - l] * f[l][j] % mod * dp[j + 1]) % mod;
                            }
                        }
                        dp = cur;
                    }
                    for (int l = 0; l <= m; l++) f[l][m] = dp[l];
                }
            }
            System.out.println(f[0][n]);
        }
    }
}
