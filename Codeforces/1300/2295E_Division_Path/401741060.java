// Codeforces: https://codeforces.com/contest/2295/E
// Problem: Division Path
// Submission: https://codeforces.com/contest/2295/submission/401741060
// Language: Java 21
// Submitted: 2026-12-11T15:33:00.000Z
// Rating: 1300
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] xs = new int[n];
            int[] ys = new int[n];
            int mx = 0;
            int my = 0;

            for (int i = 0; i < n; i++) {
                xs[i] = sc.nextInt();
                ys[i] = sc.nextInt();
                mx = Math.max(mx, xs[i]);
                my = Math.max(my, ys[i]);
            }

            int[][] g = new int[mx + 1][my + 1];
            for (int i = 0; i < n; i++) {
                g[xs[i]][ys[i]]++;
            }

            for (int x = 1; x <= mx; x++) {
                for (int y = 1; y <= my; y++) {
                    g[x][y] += Math.max(g[x - 1][y], g[x][y - 1]);
                }
            }

            System.out.println(g[mx][my]);
        }
    }
}
