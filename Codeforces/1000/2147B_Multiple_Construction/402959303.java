// Codeforces: https://codeforces.com/contest/2147/B
// Problem: Multiple Construction
// Submission: https://codeforces.com/contest/2147/submission/402959303
// Language: Java 21
// Submitted: 2026-12-20T15:07:25.000Z
// Rating: 1000
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[2 * n + 1];
            for (int x = 1; x < n; x++) {
                a[n - x] = x;
                a[n + x] = x;
            }
            a[n] = n;
            a[2 * n] = n;
            for (int i = 1; i <= 2 * n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }
}
