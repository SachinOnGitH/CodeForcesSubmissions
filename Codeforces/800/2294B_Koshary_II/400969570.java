// Codeforces: https://codeforces.com/contest/2294/B
// Problem: Koshary II
// Submission: https://codeforces.com/contest/2294/submission/400969570
// Language: Java 21
// Submitted: 2026-12-05T14:43:13.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long k = sc.nextLong();
            long lo, hi;
            if (k % 2 == 0) {
                lo = 3 * k / 2;
                hi = 5 * k / 2;
            } else {
                lo = (3 * k - 1) / 2;
                hi = (5 * k + 1) / 2;
            }
            if (x >= lo && x <= hi) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
