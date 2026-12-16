// Codeforces: https://codeforces.com/contest/1817/D
// Problem: Toy Machine
// Submission: https://codeforces.com/contest/1817/submission/402487287
// Language: Java 21
// Submitted: 2026-12-16T15:51:21.000Z
// Rating: 2700
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int mid = (n - 1) / 2;

        String ans;
        if (k == mid) {
            ans = "DL";
        } else if (k < mid) {
            ans = "LDRU".repeat(k - 1) + "L";
        } else {
            ans = "RDLU".repeat(n - 2 - k) + "LDLU".repeat(n) + "RDL";
        }

        System.out.println(ans);
    }
}
