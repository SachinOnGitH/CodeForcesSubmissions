// Codeforces: https://codeforces.com/contest/1826/E
// Problem: Walk the Runway
// Submission: https://codeforces.com/contest/1826/submission/403613061
// Language: Java 21
// Submitted: 2026-12-25T15:34:30.000Z
// Rating: 2400
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        long[] p = new long[n], dp = new long[n];
        BitSet[] pre = new BitSet[n];
        for (int j = 0; j < n; j++) {
            p[j] = sc.nextInt();
            pre[j] = new BitSet(n);
            pre[j].set(0, n);
        }
        sc.nextLine();
        int[] order = new int[n];
        int[] head = new int[n + 1], next = new int[n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(head, -1);
            String[] row = sc.nextLine().trim().split(" ");
            for (int j = 0; j < n; j++) {
                int r = Integer.parseInt(row[j]);
                next[j] = head[r];
                head[r] = j;
            }
            BitSet less = new BitSet(n);
            int k = 0;
            for (int v = 1; v <= n; v++) {
                for (int j = head[v]; j >= 0; j = next[j]) pre[j].and(less);
                for (int j = head[v]; j >= 0; j = next[j]) {
                    less.set(j);
                    if (i == 0) order[k++] = j;
                }
            }
        }
        long best = 0;
        for (int b : order) {
            for (int a = pre[b].nextSetBit(0); a >= 0; a = pre[b].nextSetBit(a + 1)) dp[b] = Math.max(dp[b], dp[a]);
            dp[b] += p[b];
            best = Math.max(best, dp[b]);
        }
        System.out.println(best);
    }
}
