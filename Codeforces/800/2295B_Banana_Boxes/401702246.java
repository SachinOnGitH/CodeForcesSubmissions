// Codeforces: https://codeforces.com/contest/2295/B
// Problem: Banana Boxes
// Submission: https://codeforces.com/contest/2295/submission/401702246
// Language: Java 21
// Submitted: 2026-12-11T14:55:31.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] pos = new int[n + 1];

            for (int i = 1; i <= n; i++) {
                int p = sc.nextInt();
                pos[p] = i;
            }

            long total = 0;
            int current = 1;

            for (int v = n; v >= 1; v--) {
                total += Math.abs(current - pos[v]);
                current = pos[v];
            }

            System.out.println(total);
        }
    }
}
