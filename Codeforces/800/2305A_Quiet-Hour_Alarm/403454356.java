// Codeforces: https://codeforces.com/contest/2305/A
// Problem: Quiet-Hour Alarm
// Submission: https://codeforces.com/contest/2305/submission/403454356
// Language: Java 21
// Submitted: 2026-12-24T14:47:06.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int a = s.nextInt(), d = s.nextInt(), l = s.nextInt(), r = s.nextInt(), k = s.nextInt();
            int x = a - d;
            while (k-- > 0) {
                x += d;
                if (x >= l && x <= r) x = r + 1;
            }
            System.out.println(x);
        }
    }
}
