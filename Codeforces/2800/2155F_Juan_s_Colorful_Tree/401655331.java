// Codeforces: https://codeforces.com/contest/2155/F
// Problem: Juan's Colorful Tree
// Submission: https://codeforces.com/contest/2155/submission/401655331
// Language: Java 21
// Submitted: 2026-12-11T08:28:26.000Z
// Rating: 2800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt(), k = sc.nextInt(), s = sc.nextInt(), q = sc.nextInt();

            int[] head = new int[n + 1];
            Arrays.fill(head, -1);
            int[] nxt = new int[2 * (n - 1)];
            int[] to = new int[2 * (n - 1)];
            int ec = 0;
            for (int i = 0; i < n - 1; i++) {
                int u = sc.nextInt(), v = sc.nextInt();
                to[ec] = v; nxt[ec] = head[u]; head[u] = ec++;
                to[ec] = u; nxt[ec] = head[v]; head[v] = ec++;
            }

            int[] sv = new int[s], sx = new int[s];
            int[] nodeStart = new int[n + 2];
            for (int i = 0; i < s; i++) {
                sv[i] = sc.nextInt();
                sx[i] = sc.nextInt();
                nodeStart[sv[i] + 1]++;
            }
            for (int i = 1; i <= n + 1; i++) nodeStart[i] += nodeStart[i - 1];
            int[] fillPos = new int[n + 2];
            for (int i = 0; i <= n; i++) fillPos[i] = nodeStart[i];
            int[] entColor = new int[s], entNode = new int[s];
            for (int i = 0; i < s; i++) {
                int p = fillPos[sv[i]]++;
                entColor[p] = sx[i];
                entNode[p] = sv[i];
            }

            int[] par = new int[n + 1];
            int[] order = new int[n];
            int qh = 0, qt = 0;
            order[qt++] = 1;
            par[1] = 0;
            while (qh < qt) {
                int u = order[qh++];
                for (int e = head[u]; e != -1; e = nxt[e]) {
                    int v = to[e];
                    if (v != par[u]) {
                        par[v] = u;
                        order[qt++] = v;
                    }
                }
            }

            int[] colStart = new int[k + 2];
            for (int i = 0; i < s; i++) colStart[entColor[i] + 1]++;
            for (int i = 1; i <= k + 1; i++) colStart[i] += colStart[i - 1];
            int[] colPos = new int[k + 2];
            for (int i = 0; i <= k; i++) colPos[i] = colStart[i];
            int[] colList = new int[s];
            for (int idx = 0; idx < n; idx++) {
                int v = order[idx];
                for (int e = nodeStart[v]; e < nodeStart[v + 1]; e++) {
                    colList[colPos[entColor[e]]++] = e;
                }
            }

            int[] top = new int[s];
            int[] stamp = new int[n + 1];
            int[] topArr = new int[n + 1];
            for (int x = 1; x <= k; x++) {
                for (int i = colStart[x]; i < colStart[x + 1]; i++) {
                    int e = colList[i];
                    int v = entNode[e];
                    int p = par[v];
                    int tp;
                    if (p != 0 && stamp[p] == x) tp = topArr[p];
                    else tp = v;
                    top[e] = tp;
                    stamp[v] = x;
                    topArr[v] = tp;
                }
            }

            long[] keys = new long[q];
            long N1 = n + 1;
            for (int i = 0; i < q; i++) {
                int u = sc.nextInt(), v = sc.nextInt();
                int su = nodeStart[u + 1] - nodeStart[u];
                int sv2 = nodeStart[v + 1] - nodeStart[v];
                int big, small;
                if (su > sv2 || (su == sv2 && u >= v)) { big = u; small = v; }
                else { big = v; small = u; }
                keys[i] = ((long) big * N1 + small) * q + i;
            }
            Arrays.sort(keys);

            int[] ans = new int[q];
            int[] val = new int[k + 1];
            int curBig = -1, prevSmall = -1, prevAns = 0;
            for (int i = 0; i < q; i++) {
                long key = keys[i];
                int idx = (int) (key % q);
                long pair = key / q;
                int big = (int) (pair / N1);
                int small = (int) (pair % N1);

                if (big != curBig) {
                    if (curBig != -1) {
                        for (int e = nodeStart[curBig]; e < nodeStart[curBig + 1]; e++)
                            val[entColor[e]] = 0;
                    }
                    for (int e = nodeStart[big]; e < nodeStart[big + 1]; e++)
                        val[entColor[e]] = top[e];
                    curBig = big;
                    prevSmall = -1;
                }
                if (small == prevSmall) {
                    ans[idx] = prevAns;
                } else {
                    int cnt = 0;
                    for (int e = nodeStart[small]; e < nodeStart[small + 1]; e++) {
                        if (val[entColor[e]] == top[e]) cnt++;
                    }
                    ans[idx] = cnt;
                    prevSmall = small;
                    prevAns = cnt;
                }
            }

            for (int i = 0; i < q; i++) {
                out.append(ans[i]);
                out.append(i + 1 < q ? ' ' : '\n');
            }
        }
        System.out.print(out);
    }
}
