// Codeforces: https://codeforces.com/contest/2285/A
// Problem: Composite Permutation
// Submission: https://codeforces.com/contest/2285/submission/402451869
// Language: Java 21
// Submitted: 2026-12-16T11:51:08.000Z
// Rating: 800
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            if (n < 4) {
                System.out.println("-1");
                continue;
            }
            int[] arr = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                arr[i] = i;
            }
            arr[1] = 4;
            arr[4] = 1;

            for (int i = 1; i <= n; i++) {
                System.out.print(arr[i]);
                System.out.print(i == n ? '\n' : ' ');
            }
        }
        sc.close();
    }
}
