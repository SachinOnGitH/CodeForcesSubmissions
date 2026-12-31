// Codeforces: https://codeforces.com/contest/2305/B
// Problem: Stable Wall
// Submission: https://codeforces.com/contest/2305/submission/403456001
// Language: Java 21
// Submitted: 2026-12-24T14:49:58.000Z
// Rating: 800
import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt(), m = s.nextInt();
            String[] a = new String[n];
            for (int i = 0; i < n; i++) a[i] = s.next();
            Arrays.sort(a, (x, y) -> y.replace(".", "").length() - x.replace(".", "").length());
            String res = "YES";
            for (int i = 1; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (a[i].charAt(j) == '#' && a[i - 1].charAt(j) == '.') res = "NO";
                }
            }
            System.out.println(res);
        }
    }
}
