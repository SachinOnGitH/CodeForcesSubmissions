// Codeforces: https://codeforces.com/contest/2066/D2
// Problem: Club of Young Aircraft Builders (hard version)
// Submission: https://codeforces.com/contest/2066/submission/403805813
// Language: Java 21
// Submitted: 2026-12-27T11:21:54.000Z
// Rating: 2900
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long mod = 1000000007;
        long[][] ch = new long[205][205];
        for (int i = 0; i < 205; i++) {
            ch[i][0] = 1;
            for (int j = 1; j <= i; j++) ch[i][j] = (ch[i - 1][j - 1] + ch[i - 1][j]) % mod;
        }
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt(), c = sc.nextInt(), m = sc.nextInt();
            int[] a = new int[m + 1];
            for (int i = 1; i <= m; i++) a[i] = sc.nextInt();
            long[] dp = new long[m + 1];
            int before = 0;
            for (int p = 1; p < m; p++)
                if (a[p] == n) before++;
            if ((a[m] == 0 || a[m] == n) && before < c) dp[m] = 1;
            for (int v = n - 1; v > 0; v--) {
                int[] above = new int[m + 1], least = new int[m + 1];
                int cnt = 0, last = 0;
                for (int p = 1; p <= m; p++) {
                    if (p > 1) {
                        above[p] = above[p - 1] + (a[p - 1] > v ? 1 : 0);
                        least[p] = least[p - 1] + (a[p - 1] >= v ? 1 : 0);
                    }
                    if (a[p] == v) {
                        cnt++;
                        last = p;
                    }
                }
                long[] next = new long[m + 1];
                for (int s = c; s <= m; s++) {
                    if (dp[s] == 0) continue;
                    int free = c - 1 - above[s], z = 0;
                    if (cnt == 0) next[s] = (next[s] + dp[s]) % mod;
                    for (int j = 1; j <= c && s - j >= c; j++) {
                        int e = s - j;
                        if (j > 1) {
                            if (a[e + 1] == v) break;
                            if (a[e + 1] == 0) z++;
                        }
                        if ((a[e] != 0 && a[e] < v) || last > e || z > free) break;
                        int k = j - cnt;
                        if (k < 0 || least[e] > c - 1) continue;
                        next[e] = (next[e] + dp[s] * ch[free - z + k][k]) % mod;
                    }
                }
                dp = next;
            }
            System.out.println(dp[c]);
        }
    }
}
