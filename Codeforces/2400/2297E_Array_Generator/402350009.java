// Codeforces: https://codeforces.com/contest/2297/E
// Problem: Array Generator
// Submission: https://codeforces.com/contest/2297/submission/402350009
// Language: Java 21
// Submitted: 2026-12-15T16:05:11.000Z
// Rating: 2400
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) throws Exception {
        StreamTokenizer in = new StreamTokenizer(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        in.nextToken();
        int t = (int) in.nval;
        while (t-- > 0) {
            in.nextToken();
            int n = (int) in.nval;
            int[][] p = new int[n][n];
            int[] s = new int[n];
            int total = 0;
            int maxS = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    in.nextToken();
                    p[i][j] = (int) in.nval;
                    s[i] = Math.max(s[i], p[i][j]);
                }
                total += s[i];
                maxS = Math.max(maxS, s[i]);
            }
            Integer[] order = new Integer[n];
            for (int i = 0; i < n; i++) {
                order[i] = i;
            }
            final int[] sf = s;
            Arrays.sort(order, (x, y) -> sf[y] - sf[x]);
            int[][] id = new int[n][];
            int[][] val = new int[n][];
            for (int i = 0; i < n; i++) {
                id[i] = new int[s[i] + 1];
                val[i] = new int[s[i] + 1];
            }
            int[] head = new int[total + 2];
            int[] nxt = new int[total + 2];
            int[] rep = new int[total + 2];
            int[] kids = new int[total + 2];
            int nodes = 0;
            int k = 1;
            for (int d = 1; d <= maxS; d++) {
                for (int q = 0; q < n; q++) {
                    int i = order[q];
                    if (s[i] < d) {
                        break;
                    }
                    int parent = id[i][d - 1];
                    int found = 0;
                    for (int c = head[parent]; c != 0; c = nxt[c]) {
                        if (p[rep[c]][i] >= d) {
                            found = c;
                            break;
                        }
                    }
                    if (found == 0) {
                        nodes++;
                        rep[nodes] = i;
                        nxt[nodes] = head[parent];
                        head[parent] = nodes;
                        kids[parent]++;
                        id[i][d] = nodes;
                        val[i][d] = kids[parent];
                        k = Math.max(k, kids[parent]);
                    } else {
                        id[i][d] = found;
                        val[i][d] = val[rep[found]][d];
                    }
                }
            }
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                for (int j = i + 1; j < n; j++) {
                    int lo = 0;
                    int hi = Math.min(s[i], s[j]);
                    while (lo < hi) {
                        int mid = (lo + hi + 1) / 2;
                        if (id[i][mid] == id[j][mid]) {
                            lo = mid;
                        } else {
                            hi = mid - 1;
                        }
                    }
                    if (lo != p[i][j]) {
                        ok = false;
                        break;
                    }
                }
            }
            if (!ok) {
                out.println("No");
                continue;
            }
            out.println("Yes");
            out.println(k);
            for (int i = 0; i < n; i++) {
                out.print(s[i]);
                for (int d = 1; d <= s[i]; d++) {
                    out.print(" ");
                    out.print(val[i][d]);
                }
                out.println();
            }
        }
        out.flush();
    }
}
