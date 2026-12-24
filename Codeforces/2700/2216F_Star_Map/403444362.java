// Codeforces: https://codeforces.com/contest/2216/F
// Problem: Star Map
// Submission: https://codeforces.com/contest/2216/submission/403444362
// Language: Java 21
// Submitted: 2026-12-24T12:46:18.000Z
// Rating: 2700
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt();
            int[][] p = new int[n][];
            for (int i = 0; i < n; i++) p[i] = new int[]{sc.nextInt(), sc.nextInt(), i + 1};
            Arrays.sort(p, (a, b) -> Integer.compare(a[0], b[0]));
            int[][] up = new int[n][], low = new int[n][];
            int u = 0, l = 0;
            List<String> res = new ArrayList<>();
            for (int[] c : p) {
                while (u > 0 && up[u - 1][1] < c[1]) {
                    u--;
                    if (u > 0) res.add(up[u - 1][2] + " " + up[u][2] + " " + c[2]);
                }
                while (l > 0 && low[l - 1][1] > c[1]) {
                    l--;
                    if (l > 0) res.add(low[l - 1][2] + " " + low[l][2] + " " + c[2]);
                }
                up[u++] = c;
                low[l++] = c;
            }
            out.println(res.size());
            for (String s : res) out.println(s);
        }
        out.close();
    }
}
