// Codeforces: https://codeforces.com/contest/2241/F
// Problem: A Bit Odd
// Submission: https://codeforces.com/contest/2241/submission/401950194
// Language: Java 21
// Submitted: 2026-12-13T06:44:18.000Z
// Rating: 1700
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int totalZeros = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') totalZeros++;
            }

            long inversions = 0;
            boolean oddExists = false;
            int onesBefore = 0;
            int zerosBefore = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    int zerosAfter = totalZeros - zerosBefore;
                    inversions += zerosAfter;
                    if (zerosAfter % 2 == 1) oddExists = true;
                    onesBefore++;
                } else {
                    if (onesBefore % 2 == 1) oddExists = true;
                    zerosBefore++;
                }
            }

            if (inversions % 2 == 1 || oddExists) {
                System.out.println("Alice");
            } else {
                System.out.println("Bob");
            }
        }
        sc.close();
    }
}
