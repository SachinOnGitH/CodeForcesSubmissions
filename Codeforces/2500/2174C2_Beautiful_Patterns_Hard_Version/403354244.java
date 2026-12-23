// Codeforces: https://codeforces.com/contest/2174/C2
// Problem: Beautiful Patterns (Hard Version)
// Submission: https://codeforces.com/contest/2174/submission/403354244
// Language: Java 21
// Submitted: 2026-12-23T13:04:02.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long p = sc.nextLong();
            long q = 1;
            long base = m;
            long e = p - 2;
            while (e > 0) {
                if (e % 2 == 1) {
                    q = q * base % p;
                }
                base = base * base % p;
                e = e / 2;
            }
            int size = n / 2 + 1;
            long[] oddSum = new long[size];
            long[] oddFix = new long[size];
            long[] evenSum = new long[size];
            long[] evenFix = new long[size];
            long power = 1;
            long sum1 = 0;
            long max1 = 0;
            long sum2 = 0;
            long max2 = 0;
            for (int h = 0; h < size; h++) {
                sum1 = (sum1 + power) % p;
                max1 = (max1 + (2 * h + 1) * power) % p;
                oddSum[h] = sum1;
                oddFix[h] = (max1 - sum1 * sum1 % p + p) % p;
                if (h > 0) {
                    sum2 = (sum2 + power) % p;
                    max2 = (max2 + (2 * h - 1) * power) % p;
                    evenSum[h] = sum2;
                    evenFix[h] = (max2 - sum2 * sum2 % p + p) % p;
                }
                power = power * q % p;
            }
            long total = 0;
            long fix = 0;
            for (int i = 0; i < n; i++) {
                int odd = Math.min(i, n - 1 - i);
                int even = Math.min(i, n - i);
                total = (total + oddSum[odd] + evenSum[even]) % p;
                fix = (fix + oddFix[odd] + evenFix[even]) % p;
            }
            long answer = (total * total + fix) % p;
            System.out.println(answer);
            t--;
        }
    }
}
