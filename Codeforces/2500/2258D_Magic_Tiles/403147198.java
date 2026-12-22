// Codeforces: https://codeforces.com/contest/2258/D
// Problem: Magic Tiles
// Submission: https://codeforces.com/contest/2258/submission/403147198
// Language: Java 21
// Submitted: 2026-12-22T06:25:18.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            long[] l1 = new long[n];
            long[] r1 = new long[n];
            long[] l2 = new long[m];
            long[] r2 = new long[m];
            for (int a = 0; a < n; a++) {
                l1[a] = sc.nextLong();
                r1[a] = sc.nextLong();
            }
            for (int a = 0; a < m; a++) {
                l2[a] = sc.nextLong();
                r2[a] = sc.nextLong();
            }
            int size = 4 * (n + m) + 10;
            int[] type = new int[size];
            long[] len = new long[size];
            int cnt = 0;
            int i = 0;
            int j = 0;
            long pos = 0;
            while (i < n || j < m) {
                boolean inA = i < n && l1[i] <= pos;
                boolean inB = j < m && l2[j] <= pos;
                if (!inA && !inB) {
                    long next;
                    if (i < n && j < m) next = Math.min(l1[i], l2[j]);
                    else if (i < n) next = l1[i];
                    else next = l2[j];
                    type[cnt] = 0;
                    len[cnt] = 1;
                    cnt++;
                    pos = next;
                } else if (inA && inB) {
                    long end = Math.min(r1[i], r2[j]);
                    type[cnt] = 3;
                    len[cnt] = end - pos + 1;
                    cnt++;
                    pos = end + 1;
                    if (pos > r1[i]) i++;
                    if (pos > r2[j]) j++;
                } else if (inA) {
                    long end = r1[i];
                    if (j < m && l2[j] - 1 < end) end = l2[j] - 1;
                    type[cnt] = 1;
                    len[cnt] = end - pos + 1;
                    cnt++;
                    pos = end + 1;
                    if (pos > r1[i]) i++;
                } else {
                    long end = r2[j];
                    if (i < n && l1[i] - 1 < end) end = l1[i] - 1;
                    type[cnt] = 2;
                    len[cnt] = end - pos + 1;
                    cnt++;
                    pos = end + 1;
                    if (pos > r2[j]) j++;
                }
            }
            int[] ty = new int[size];
            for (int a = 0; a < cnt; a++) {
                ty[a] = type[a];
                if (type[a] == 3) {
                    int left = 0;
                    int right = 0;
                    if (a > 0) left = type[a - 1];
                    if (a + 1 < cnt) right = type[a + 1];
                    if (left == right) {
                        if (left == 0) ty[a] = 1;
                        else ty[a] = left;
                    } else if (left == 0) {
                        ty[a] = right;
                    } else if (right == 0) {
                        ty[a] = left;
                    }
                }
            }
            long[] rl = new long[size];
            long[] zl = new long[size];
            long[] res = new long[size];
            int c = 0;
            int p = 0;
            int last = 0;
            for (int a = 0; a <= cnt; a++) {
                int w = 0;
                if (a < cnt) w = ty[a];
                if (w == 0) {
                    if (p > 0) {
                        long[][] prev = new long[2][p];
                        long[][] cur = new long[2][p];
                        long[] cand = new long[p];
                        for (int q = 0; q < p; q++) {
                            for (int cc = 0; cc < 2; cc++) {
                                boolean have = false;
                                for (int cp = 0; cp < 2; cp++) {
                                    if (q == 0 && cp == 1) continue;
                                    long x = rl[q];
                                    if (cc == 0) x += zl[q];
                                    if (q > 0 && cp == 1) x += zl[q - 1];
                                    int q2 = 0;
                                    boolean put = false;
                                    for (int u = 0; u < q; u++) {
                                        if (!put && x >= prev[cp][u]) {
                                            cand[q2++] = x;
                                            put = true;
                                        }
                                        cand[q2++] = prev[cp][u];
                                    }
                                    if (!put) cand[q2++] = x;
                                    boolean better = !have;
                                    if (have) {
                                        for (int u = 0; u <= q; u++) {
                                            if (cand[u] != cur[cc][u]) {
                                                better = cand[u] > cur[cc][u];
                                                break;
                                            }
                                        }
                                    }
                                    if (better) {
                                        for (int u = 0; u <= q; u++) cur[cc][u] = cand[u];
                                        have = true;
                                    }
                                }
                            }
                            long[][] tmp = prev;
                            prev = cur;
                            cur = tmp;
                        }
                        for (int u = 0; u < p; u++) res[c++] = prev[0][u];
                    }
                    p = 0;
                    last = 0;
                } else if (w == 3) {
                    zl[p - 1] = len[a];
                    last = 3;
                } else {
                    if (last == w) {
                        rl[p - 1] += len[a];
                    } else {
                        rl[p] = len[a];
                        zl[p] = 0;
                        p++;
                    }
                    last = w;
                }
            }
            for (int a = 1; a < c; a++) {
                long v = res[a];
                int b = a - 1;
                while (b >= 0 && res[b] < v) {
                    res[b + 1] = res[b];
                    b--;
                }
                res[b + 1] = v;
            }
            System.out.println(c);
            for (int a = 0; a < c; a++) {
                if (a > 0) System.out.print(" ");
                System.out.print(res[a]);
            }
            System.out.println();
        }
    }
}
