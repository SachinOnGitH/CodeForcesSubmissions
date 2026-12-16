// Codeforces: https://codeforces.com/contest/2285/C
// Problem: Max Substitution
// Submission: https://codeforces.com/contest/2285/submission/402461399
// Language: Java 21
// Submitted: 2026-12-16T12:49:51.000Z
// Rating: 1400
import java.util.*;

public class Main {
    static long mod = 1000000007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);

            if (n > 1 && a[n - 1] == a[n - 2]) {
                System.out.println(1);
                continue;
            }

            long ans = a[n - 1] % mod;
            int count = 2;

            for (int i = n - 2; i >= 0; i--) {
                if (i > 0 && a[i] == a[i - 1]) {
                    break;
                }
                ans = (ans + power(a[i] - 1, count)) % mod;
                count++;
            }

            System.out.println(ans);
        }
    }

    static long power(long x, int y) {
        long res = 1;
        while (y > 0) {
            if (y % 2 == 1) {
                res = (res * x) % mod;
            }
            x = (x * x) % mod;
            y = y / 2;
        }
        return res;
    }
}
