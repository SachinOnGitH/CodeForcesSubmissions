// Codeforces: https://codeforces.com/contest/2272/C
// Problem: Yet Another Black Cell Problem
// Submission: https://codeforces.com/contest/2272/submission/396138873
// Language: Java 21
// Submitted: 2026-10-26T15:12:10.000Z
// Rating: 1300
import java.io.*;
import java.util.*;

public class Main {

    static boolean works(long[] a, int x, long k) {
        int n = a.length;
        int used = 0;
        long reach = -1;
        for (int i = 0; i < n; i++) {
            boolean leftFar = i == 0 || a[i] - a[i - 1] > k;
            boolean rightFar = i == n - 1 || a[i + 1] - a[i] > k;
            if (leftFar && rightFar) {
                if (a[i] > reach) {
                    used++;
                    reach = a[i] + 2 * k;
                    if (used > x) {
                        return false;
                    }
                }
            }
        }
        return used <= x;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int x = Integer.parseInt(st.nextToken());
            long[] a = new long[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(st.nextToken());
            }

            long lo = 1;
            long hi = 1000000000L;
            while (lo < hi) {
                long mid = (lo + hi) / 2;
                if (works(a, x, mid)) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            out.append(lo).append("\n");
        }

        System.out.print(out);
    }
}
