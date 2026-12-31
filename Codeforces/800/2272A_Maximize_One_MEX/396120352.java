// Codeforces: https://codeforces.com/contest/2272/A
// Problem: Maximize One MEX
// Submission: https://codeforces.com/contest/2272/submission/396120352
// Language: Java 21
// Submitted: 2026-10-26T14:43:41.000Z
// Rating: 800
import java.util.*;

public class Main {

    static int kthLargest(int[] a, int k) {
        int n = a.length;
        boolean[] seen = new boolean[n + 2];
        int[] f = new int[n];
        int mex = 0;
        for (int i = 0; i < n; i++) {
            seen[a[i]] = true;
            while (seen[mex]) {
                mex++;
            }
            f[i] = mex;
        }
        Arrays.sort(f);
        return f[n - k];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int best = kthLargest(a, k);
            int bestI = -1;
            int bestJ = -1;

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;

                    int value = kthLargest(a, k);
                    if (value > best) {
                        best = value;
                        bestI = i + 1;
                        bestJ = j + 1;
                    }

                    tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }

            if (bestI == -1) {
                out.append(-1).append("\n");
            } else {
                out.append(bestI).append(" ").append(bestJ).append("\n");
            }
        }

        System.out.print(out);
    }
}
