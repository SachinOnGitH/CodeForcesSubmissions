// Codeforces: https://codeforces.com/contest/2277/B
// Problem: Sequence Decreasing
// Submission: https://codeforces.com/contest/2277/submission/395844594
// Language: Java 21
// Submitted: 2026-10-24T11:42:05.000Z
// Rating: 900
import java.util.*;
public class Main23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            boolean possible = false;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                if (x < n) {
                    possible = true;
                }
            }

            System.out.println(possible ? n : 0);
        }

        sc.close();
    }
}
