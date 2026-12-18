// Codeforces: https://codeforces.com/contest/2279/B
// Problem: Balanced Subsets
// Submission: https://codeforces.com/contest/2279/submission/402594284
// Language: Java 21
// Submitted: 2026-12-17T14:53:59.000Z
// Rating: 1700
import java.util.Scanner;
public class Main {
    static final int MOD = 998244353;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int max = 3 * n;
            boolean[] present = new boolean[max + 1];
            for (int i = 0; i < n; i++) {
                present[sc.nextInt()] = true;
            }
            long[] dp = new long[24];
            long[] next = new long[24];
            dp[0] = 1;
            for (int x = max; x >= 1; x--) {
                for (int i = 0; i < 24; i++) next[i] = 0;
                for (int mask = 0; mask < 8; mask++) {
                    for (int bad = 0; bad < 3; bad++) {
                        long cur = dp[mask * 3 + bad];
                        if (cur == 0) continue;
                        int skipMask = (mask << 1) & 7;
                        int idx = skipMask * 3 + bad;
                        next[idx] = (next[idx] + cur) % MOD;
                        if (present[x]) {
                            int takeMask = ((mask << 1) | 1) & 7;
                            int newBad = bad;
                            if (Integer.bitCount(mask) != 2) {
                                newBad++;
                            }
                            if (newBad <= 2) {
                                int idx2 = takeMask * 3 + newBad;
                                next[idx2] = (next[idx2] + cur) % MOD;
                            }
                        }
                    }
                }
                long[] tmp = dp;
                dp = next;
                next = tmp;
            }
            long total = 0;
            for (int i = 0; i < 24; i++) {
                total = (total + dp[i]) % MOD;
            }
            total = (total - 1 + MOD) % MOD;
            System.out.println(total);
        }
    }
}
