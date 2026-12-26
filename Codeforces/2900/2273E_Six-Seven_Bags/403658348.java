// Codeforces: https://codeforces.com/contest/2273/E
// Problem: Six-Seven Bags
// Submission: https://codeforces.com/contest/2273/submission/403658348
// Language: Java 21
// Submitted: 2026-12-26T06:45:19.000Z
// Rating: 2900
import java.util.*;
import java.io.*;
public class Main {
    static int n, q, size;
    static int[][] code;
    static void build(int pos, int v, boolean has, int[] cur) {
        if (size == n) return;
        if (pos == q) {
            code[size++] = cur.clone();
            return;
        }
        for (int d = pos == q - 1 && !has ? v : 0; d <= v && size < n; d++) {
            cur[pos] = d;
            build(pos + 1, v, has || d == v, cur);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        for (int t = sc.nextInt(); t > 0; t--) {
            n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt() * 1000000L + i;
            Arrays.sort(a);
            q = 1;
            for (int r = 0; r < n; r++) {
                long base = a[r] / 1000000 + 1;
                while (true) {
                    long p = 1;
                    for (int j = 0; j < q && p <= r; j++) p *= base;
                    if (p > r) break;
                    q++;
                }
            }
            code = new int[n][];
            size = 0;
            for (int v = 0; size < n; v++) build(0, v, false, new int[q]);
            int[] rank = new int[n];
            for (int r = 0; r < n; r++) rank[(int) (a[r] % 1000000)] = r;
            int[] res = new int[q];
            for (int j = 0; j < q; j++) {
                long sum = 0;
                out.print("?");
                for (int i = 0; i < n; i++) {
                    out.print(" " + code[rank[i]][j]);
                    sum += code[rank[i]][j];
                }
                out.println();
                out.flush();
                long w = sc.nextLong();
                if (w == -1) return;
                res[j] = (int) (7 * sum - w);
            }
            for (int i = 0; i < n; i++) {
                if (Arrays.equals(code[rank[i]], res)) {
                    out.println("! " + (i + 1));
                    out.flush();
                    break;
                }
            }
        }
    }
}
