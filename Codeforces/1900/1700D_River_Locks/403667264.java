// Codeforces: https://codeforces.com/contest/1700/D
// Problem: River Locks
// Submission: https://codeforces.com/contest/1700/submission/403667264
// Language: Java 21
// Submitted: 2026-12-26T08:25:51.000Z
// Rating: 1900
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int n = sc.nextInt();
        long sum = 0, min = 0;
        for (int i = 1; i <= n; i++) {
            sum += sc.nextInt();
            min = Math.max(min, (sum + i - 1) / i);
        }
        int q = sc.nextInt();
        while (q-- > 0) {
            long t = sc.nextInt();
            if (t < min) out.println(-1);
            else out.println((sum + t - 1) / t);
        }
        out.close();
    }
}
