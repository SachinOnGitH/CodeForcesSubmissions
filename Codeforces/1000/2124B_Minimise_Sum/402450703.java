// Codeforces: https://codeforces.com/contest/2124/B
// Problem: Minimise Sum
// Submission: https://codeforces.com/contest/2124/submission/402450703
// Language: Java 21
// Submitted: 2026-12-16T11:43:02.000Z
// Rating: 1000
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int first = sc.nextInt();
            int second = sc.nextInt();

            for (int i = 2; i < n; i++) {
                sc.nextInt();
            }

            System.out.println(first + Math.min(first, second));
        }

        sc.close();
    }
}
