// Codeforces: https://codeforces.com/contest/2294/A
// Problem: Domino String
// Submission: https://codeforces.com/contest/2294/submission/400964824
// Language: Java 21
// Submitted: 2026-12-05T14:37:22.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int k = 1;
            while (k < n && s.charAt(k) == s.charAt(0)) {
                k++;
            }
            System.out.println(k);
        }
    }
}
