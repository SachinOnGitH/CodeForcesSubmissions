// Codeforces: https://codeforces.com/contest/2285/E
// Problem: Arithmetic Subarray
// Submission: https://codeforces.com/contest/2285/submission/403573544
// Language: Java 21
// Submitted: 2026-12-25T07:52:45.000Z
// Rating: 2500
import java.util.*;
public class Main {
    static int[] pos = new int[20500000], nxt = new int[20500000];
    static int find(int[] h, int[] key, int d) {
        int s = (d * -1640531535) >>> 7 & (h.length - 1);
        while (h[s] != 0 && key[h[s] - 1] != d) s = (s + 1) & (h.length - 1);
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt(), k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            int m = Math.min(k + 1, n), rows = m + 1;
            int cap = Integer.highestOneBit(m) * 4;
            int[][] h = new int[rows][cap], key = new int[rows][m], node = new int[rows][m], start = new int[rows][m], cnt = new int[rows][m];
            int total = 0, best = 1;
            for (int i = 0; i < n; i++) {
                int r = i % rows, size = 0;
                Arrays.fill(h[r], 0);
                for (int g = 1; g <= m && g <= i; g++) {
                    int diff = a[i] - a[i - g];
                    if (diff % g != 0) continue;
                    int d = diff / g;
                    int s = find(h[r], key[r], d);
                    if (h[r][s] != 0) continue;
                    int q = (i - g) % rows;
                    int e = h[q][find(h[q], key[q], d)] - 1;
                    int par, st, c;
                    if (e < 0) {
                        par = total++;
                        pos[par] = i - g;
                        st = par;
                        c = 1;
                    } else {
                        par = node[q][e];
                        st = start[q][e];
                        c = cnt[q][e];
                    }
                    int cur = total++;
                    pos[cur] = i;
                    nxt[par] = cur;
                    c++;
                    while (i - pos[st] + 1 - c > k) {
                        st = nxt[st];
                        c--;
                    }
                    best = Math.max(best, c);
                    key[r][size] = d;
                    node[r][size] = cur;
                    start[r][size] = st;
                    cnt[r][size] = c;
                    h[r][s] = ++size;
                }
            }
            System.out.println(Math.min(n, best + k));
        }
    }
}
