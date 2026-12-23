// Codeforces: https://codeforces.com/contest/2023/B
// Problem: Skipping
// Submission: https://codeforces.com/contest/2023/submission/403332540
// Language: Java 21
// Submitted: 2026-12-23T08:50:50.000Z
// Rating: 1700
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            int[] b = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt() - 1;
            }
            long[] tree = new long[2 * n];
            for (int i = 0; i < 2 * n; i++) {
                tree[i] = Long.MAX_VALUE;
            }
            long prefix = 0;
            long answer = 0;
            for (int i = 0; i < n; i++) {
                long cost = Long.MAX_VALUE;
                for (int p = i + n; p > 0; p = p / 2) {
                    cost = Math.min(cost, tree[p]);
                }
                if (i == 0) {
                    cost = 0;
                }
                if (cost == Long.MAX_VALUE) {
                    break;
                }
                prefix = prefix + a[i];
                answer = Math.max(answer, prefix - cost);
                long value = cost + a[i];
                int left = i + 1 + n;
                int right = b[i] + 1 + n;
                while (left < right) {
                    if (left % 2 == 1) {
                        tree[left] = Math.min(tree[left], value);
                        left++;
                    }
                    if (right % 2 == 1) {
                        right--;
                        tree[right] = Math.min(tree[right], value);
                    }
                    left = left / 2;
                    right = right / 2;
                }
            }
            System.out.println(answer);
            t--;
        }
    }
}
