// Codeforces: https://codeforces.com/contest/2059/E1
// Problem: Stop Gaming (Easy Version)
// Submission: https://codeforces.com/contest/2059/submission/403416658
// Language: Java 21
// Submitted: 2026-12-24T07:01:13.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int len = n * m;
            int[] a = new int[len];
            for (int i = 0; i < len; i++) {
                a[i] = sc.nextInt();
            }
            int[] pos = new int[2 * len + 1];
            for (int i = 1; i <= len; i++) {
                pos[sc.nextInt()] = i;
            }
            int prev = -1;
            int best = 0;
            boolean ok = true;
            for (int i = 0; i < len; i++) {
                int p = pos[a[i]] - 1;
                if (p <= prev || (p > prev + 1 && i > 0 && !ok)) {
                    break;
                }
                ok = i % m + p - i >= m - 1;
                if (ok || p == len - 1) {
                    best = i + 1;
                }
                prev = p;
            }
            System.out.println(len - best);
        }
    }
}
