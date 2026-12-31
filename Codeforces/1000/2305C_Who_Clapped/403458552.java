// Codeforces: https://codeforces.com/contest/2305/C
// Problem: Who Clapped?
// Submission: https://codeforces.com/contest/2305/submission/403458552
// Language: Java 21
// Submitted: 2026-12-24T14:52:47.000Z
// Rating: 1000
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = s.nextInt();
            int c = 0;
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                if (i > 0 && Math.abs(a[i] - a[i - 1]) > 1) ok = false;
                if ((i == 0 || a[i - 1] >= a[i]) && (i == n - 1 || a[i + 1] >= a[i])) c++;
            }
            System.out.println(ok ? c : -1);
        }
    }
}
