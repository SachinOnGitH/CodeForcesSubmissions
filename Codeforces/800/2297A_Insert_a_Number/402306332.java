// Codeforces: https://codeforces.com/contest/2297/A
// Problem: Insert a Number
// Submission: https://codeforces.com/contest/2297/submission/402306332
// Language: Java 21
// Submitted: 2026-12-15T14:38:43.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            for (int i = 1; i <= n; i++) {
                long ans = 0;
                for (int pos = 0; pos <= i; pos++) {
                    long[] b = new long[i + 1];
                    int k = 0;
                    for (int j = 0; j < i; j++) {
                        if (j == pos) {
                            b[k++] = x;
                        }
                        b[k++] = a[j];
                    }
                    if (pos == i) {
                        b[k] = x;
                    }
                    long mx = 0;
                    long sum = 0;
                    for (int j = 0; j <= i; j++) {
                        if (b[j] > mx) {
                            mx = b[j];
                        }
                        sum += mx;
                    }
                    if (sum > ans) {
                        ans = sum;
                    }
                }
                System.out.print(ans + " ");
            }
            System.out.println();
        }
    }
}
