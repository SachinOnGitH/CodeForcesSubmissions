// Codeforces: https://codeforces.com/contest/2305/H
// Problem: Tool Rental
// Submission: https://codeforces.com/contest/2305/submission/403499235
// Language: Java 21
// Submitted: 2026-12-24T15:49:48.000Z
// Rating: 2200
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int N = 1 << k;
            int[] a = new int[n];
            int[] c = new int[N];
            int[] dp = new int[N];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                c[a[i]]++;
            }
            for (int i = 0; i < n; i++) {
                int b = sc.nextInt();
                c[b]++;
                c[a[i] | b]--;
            }
            for (int j = 0; j < k; j++) {
                for (int s = 0; s < N; s++) {
                    if ((s >> j & 1) == 1) c[s] += c[s ^ 1 << j];
                }
            }
            for (int s = 1; s < N; s++) {
                int size = Integer.bitCount(s);
                dp[s] = Integer.MAX_VALUE;
                for (int m = s; m > 0; m &= m - 1) {
                    int p = s ^ (m & -m);
                    dp[s] = Math.min(dp[s], dp[p] + size * (c[s] - c[p]));
                }
            }
            System.out.println(dp[N - 1]);
        }
    }
}
