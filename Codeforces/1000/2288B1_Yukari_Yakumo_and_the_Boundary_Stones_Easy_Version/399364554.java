// Codeforces: https://codeforces.com/contest/2288/B1
// Problem: Yukari Yakumo and the Boundary Stones (Easy Version)
// Submission: https://codeforces.com/contest/2288/submission/399364554
// Language: Java 21
// Submitted: 2026-11-21T14:55:43.000Z
// Rating: 1000
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int yanhee = sc.nextInt();
            int taper = sc.nextInt();
            int reira = sc.nextInt();
            String ojaas = sc.next();

            boolean[][] tae = new boolean[110][110];
            tae[yanhee][taper] = true;
            int ishhim = yanhee + taper;

            for (int k = 0; k < reira; k++) {
                char c = ojaas.charAt(k);
                boolean[][] rack = new boolean[110][110];

                for (int i = 0; i <= 105; i++) {
                    for (int j = 0; j <= 105; j++) {
                        if (!tae[i][j]) continue;
                        if (c == '+') {
                            if (i > 0) rack[i - 1][j + 1] = true;
                            if (j > 0) rack[i][j + 1] = true;
                        } else {
                            if (j > 0) rack[i + 1][j - 1] = true;
                            if (i > 0) rack[i - 1][j] = true;
                        }
                    }
                }

                tae = rack;
                for (int i = 0; i <= 105; i++) {
                    for (int j = 0; j <= 105; j++) {
                        if (tae[i][j]) ishhim = Math.max(ishhim, i + j);
                    }
                }
            }
            System.out.println(ishhim);
        }
    }
}
