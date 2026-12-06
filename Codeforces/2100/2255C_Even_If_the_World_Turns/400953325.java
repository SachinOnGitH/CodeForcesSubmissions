// Codeforces: https://codeforces.com/contest/2255/C
// Problem: Even If the World Turns
// Submission: https://codeforces.com/contest/2255/submission/400953325
// Language: Java 21
// Submitted: 2026-12-05T13:02:06.000Z
// Rating: 2100
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mode = sc.next();
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            boolean[][] black = new boolean[n + 1][n + 1];
            long w = 0, sumR = 0, sumC = 0;
            for (int r = 1; r <= n; r++) {
                String line = sc.next();
                for (int c = 1; c <= n; c++) {
                    if (line.charAt(c - 1) == '#') {
                        black[r][c] = true;
                        w++;
                        sumR += r;
                        sumC += c;
                    }
                }
            }

            if (mode.equals("first")) {
                int rx = sc.nextInt();
                int cx = sc.nextInt();
                int tr = (int) ((((w * rx - sumR) % n) + n) % n);
                int tc = (int) ((((w * cx - sumC) % n) + n) % n);

                if (tr == 0 && tc == 0) {
                    System.out.println("1 1 1 1");
                    continue;
                }

                boolean found = false;
                for (int r = 1; r <= n && !found; r++) {
                    for (int c = 1; c <= n && !found; c++) {
                        if (!black[r][c]) continue;
                        int r2 = (r - 1 + tr) % n + 1;
                        int c2 = (c - 1 + tc) % n + 1;
                        if (!black[r2][c2]) {
                            System.out.println(r + " " + c + " " + r2 + " " + c2);
                            found = true;
                        }
                    }
                }
            } else {
                int wm = (int) (w % n);
                int inv = 1;
                for (int k = 1; k < n; k++) {
                    if ((long) k * wm % n == 1) {
                        inv = k;
                        break;
                    }
                }
                int rr = (int) ((sumR % n) * inv % n);
                int cc = (int) ((sumC % n) * inv % n);
                if (rr == 0) rr = n;
                if (cc == 0) cc = n;
                System.out.println(rr + " " + cc);
            }
        }
    }
}
