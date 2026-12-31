// Codeforces: https://codeforces.com/contest/2293/A
// Problem: Sticky Key
// Submission: https://codeforces.com/contest/2293/submission/402119829
// Language: Java 21
// Submitted: 2026-12-14T14:37:39.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int count = 0;

            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i - 1)
                        && (i == 1 || s.charAt(i - 1) != s.charAt(i - 2))) {
                    count++;
                }
            }

            System.out.println(count);
        }
        sc.close();
    }
}
