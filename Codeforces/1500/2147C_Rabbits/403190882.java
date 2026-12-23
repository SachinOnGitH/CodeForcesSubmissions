// Codeforces: https://codeforces.com/contest/2147/C
// Problem: Rabbits
// Submission: https://codeforces.com/contest/2147/submission/403190882
// Language: Java 21
// Submitted: 2026-12-22T13:57:59.000Z
// Rating: 1500
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            char[] s = sc.next().toCharArray();
            boolean ok = true;
            boolean r0 = true;
            boolean r1 = false;
            for (int i = 0; i < n; i++) {
                if (s[i] != '0') continue;
                boolean needy = i > 0 && i < n - 1 && s[i - 1] == '1' && s[i + 1] == '1';
                boolean hasNext = i + 2 < n && s[i + 1] == '1' && s[i + 2] == '0';
                boolean hasPrev = i >= 2 && s[i - 1] == '1' && s[i - 2] == '0';
                if (!hasPrev) {
                    r0 = true;
                    r1 = false;
                }
                boolean n0 = r1 || (r0 && !needy);
                boolean n1 = r0 && hasNext;
                r0 = n0;
                r1 = n1;
                if (!hasNext && !r0) ok = false;
            }
            if (ok) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
