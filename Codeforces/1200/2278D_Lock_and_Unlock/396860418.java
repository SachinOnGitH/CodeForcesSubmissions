// Codeforces: https://codeforces.com/contest/2278/D
// Problem: Lock and Unlock
// Submission: https://codeforces.com/contest/2278/submission/396860418
// Language: Java 21
// Submitted: 2026-10-31T15:26:05.000Z
// Rating: 1200
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long[] a = new long[n];
            long sum = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            Arrays.sort(a);

            long median = a[n / 2];

            for (int i = 0; i < n; i++) {
                sum += Math.abs(a[i] - median);
            }

            long operations = a[n - 1] - a[0];

            System.out.println(sum + " " + operations);
        }

        sc.close();
    }
}
