// Codeforces: https://codeforces.com/contest/2113/C
// Problem: Smilo and Minecraft
// Submission: https://codeforces.com/contest/2113/submission/403087280
// Language: Java 21
// Submitted: 2026-12-21T15:51:15.000Z
// Rating: 1700
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            char[][] g = new char[n][];
            int[][] p = new int[n + 1][m + 1];
            for (int i = 0; i < n; i++) {
                g[i] = sc.next().toCharArray();
                for (int j = 0; j < m; j++) {
                    int v = 0;
                    if (g[i][j] == 'g') v = 1;
                    p[i + 1][j + 1] = p[i][j + 1] + p[i + 1][j] - p[i][j] + v;
                }
            }
            int total = p[n][m];
            int minLoss = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (g[i][j] == '.') {
                        int r1 = Math.max(0, i - k + 1);
                        int r2 = Math.min(n - 1, i + k - 1);
                        int c1 = Math.max(0, j - k + 1);
                        int c2 = Math.min(m - 1, j + k - 1);
                        int loss = p[r2 + 1][c2 + 1] - p[r1][c2 + 1] - p[r2 + 1][c1] + p[r1][c1];
                        minLoss = Math.min(minLoss, loss);
                    }
                }
            }
            System.out.println(total - minLoss);
        }
    }
}
