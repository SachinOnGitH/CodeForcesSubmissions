// Codeforces: https://codeforces.com/contest/2284/A1
// Problem: 15K4JR3B (Easy Version)
// Submission: https://codeforces.com/contest/2284/submission/397585117
// Language: Java 21
// Submitted: 2026-11-06T14:38:19.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            long lowkey = n / 2;
            long highkey = n - lowkey;
            long mogged = lowkey * highkey;
            sb.append(mogged).append('\n');
        }
        System.out.print(sb);
    }
}
