// Codeforces: https://codeforces.com/contest/2185/H
// Problem: BattleCows 2
// Submission: https://codeforces.com/contest/2185/submission/403510148
// Language: Java 21
// Submitted: 2026-12-24T16:13:07.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    static int n;
    static int[] tree;
    static int cut(int i, int r) {
        int c = 0;
        for (int j = i; j > 0; j -= j & -j) c += tree[j];
        if (c <= r) return 0;
        int need = c - r, pos = 0;
        for (int step = Integer.highestOneBit(n); step > 0; step /= 2) {
            if (pos + step <= n && tree[pos + step] < need) {
                pos += step;
                need -= tree[pos];
            }
        }
        return pos + 1;
    }
    static int first(long[] pre, long v) {
        int l = 0, r = n + 1;
        while (l < r) {
            int m = (l + r) / 2;
            if (pre[m] >= v) r = m;
            else l = m + 1;
        }
        return l;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        for (int t = sc.nextInt(); t > 0; t--) {
            n = sc.nextInt();
            int k = sc.nextInt();
            long[] pre = new long[n + 1];
            long[][] a = new long[n][], d = new long[n][];
            for (int i = 0; i < n; i++) {
                long v = sc.nextInt();
                a[i] = new long[]{v, i};
                d[i] = new long[]{v - pre[i], i};
                pre[i + 1] = pre[i] + v;
            }
            int[] s = new int[n + 1];
            for (int i = n - 1; i >= 0; i--) s[i] = s[i + 1] + (d[i][0] > 0 ? 1 : 0);
            int p = 0, q = 0;
            while (s[p + 1] > k) p++;
            if (k == 0) q = n;
            else while (s[q + 1] > k - 1) q++;
            Arrays.sort(a, (x, y) -> Long.compare(y[0], x[0]));
            Arrays.sort(d, (x, y) -> Long.compare(y[0], x[0]));
            tree = new int[n + 1];
            int[] res = new int[n];
            int j = 0;
            for (long[] c : a) {
                long v = c[0];
                int i = (int) c[1];
                while (j < n && d[j][0] > v) {
                    for (int x = (int) d[j][1] + 1; x <= n; x += x & -x) tree[x]++;
                    j++;
                }
                int m = Math.min(n, first(pre, 2 * v) - 1);
                int ans = Math.max(0, m - Math.max(i + 1, p)) + Math.max(0, n - Math.max(Math.max(i + 1, m), q));
                int rem = k - s[i + 1];
                if (rem >= 0) {
                    int g = first(pre, v);
                    ans += Math.max(0, Math.min(i, g - 1) - cut(i, rem) + 1);
                    if (rem > 0) ans += Math.max(0, i - Math.max(g, cut(i, rem - 1)) + 1);
                }
                res[i] = ans;
            }
            for (int x : res) out.print(x + " ");
            out.println();
        }
        out.close();
    }
}
