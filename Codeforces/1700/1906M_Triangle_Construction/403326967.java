// Codeforces: https://codeforces.com/contest/1906/M
// Problem: Triangle Construction
// Submission: https://codeforces.com/contest/1906/submission/403326967
// Language: Java 21
// Submitted: 2026-12-23T07:38:19.000Z
// Rating: 1700
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long total = 0;
        long max = 0;

        for (int i = 0; i < n; i++) {
            long a = sc.nextLong();
            total = total + a;

            if (a > max) {
                max = a;
            }
        }

        long answer = Math.min(total / 3, total - max);

        System.out.println(answer);
    }
}
