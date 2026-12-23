// Codeforces: https://codeforces.com/contest/2252/D
// Problem: Array Replacement
// Submission: https://codeforces.com/contest/2252/submission/403341674
// Language: Java 21
// Submitted: 2026-12-23T10:45:57.000Z
// Rating: 1700
import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            long[] d = new long[n - 1];
            for (int i = 0; i < n - 1; i++) {
                d[i] = a[i + 1] - a[i];
            }
            int start = 0;
            while (start < n - 1) {
                int end = start + 1;
                while (end < n - 1 && Math.abs(d[end] % 2) == Math.abs(d[start] % 2)) {
                    end++;
                }
                Arrays.sort(d, start, end);
                start = end;
            }
            long current = a[0];
            System.out.print(current);
            for (int i = 0; i < n - 1; i++) {
                current = current + d[i];
                System.out.print(" " + current);
            }
            System.out.println();
            t--;
        }
    }
}
