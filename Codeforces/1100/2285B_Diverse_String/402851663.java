// Codeforces: https://codeforces.com/contest/2285/B
// Problem: Diverse String
// Submission: https://codeforces.com/contest/2285/submission/402851663
// Language: Java 21
// Submitted: 2026-12-19T18:05:46.000Z
// Rating: 1100
import java.util.Scanner;

public class Main {

    static long diversity(long n, long m) {
        long zeros = n - m;
        return m * (m + 1) / 2 + zeros * (zeros + 1) / 2 + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();

            int ones = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    ones++;
                }
            }

            int low = Math.max(0, ones - k);
            int high = Math.min(n, ones + k);

            long best = Math.max(diversity(n, low), diversity(n, high));
            System.out.println(best);
        }
    }
}
