// Codeforces: https://codeforces.com/contest/2297/D1
// Problem: Add and Protect (easy version)
// Submission: https://codeforces.com/contest/2297/submission/402324502
// Language: Java 21
// Submitted: 2026-12-15T15:08:48.000Z
// Rating: 1600
import java.util.Scanner;
public class Main {
    static long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += sc.nextLong();
            }
            long g = gcd(n - 1, m);
            long full = (long) n * (m - 1);
            long r = (full - sum) % g;
            System.out.println(full - r);
        }
    }
}
