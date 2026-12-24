// Codeforces: https://codeforces.com/contest/2101/D
// Problem: Mani and Segments
// Submission: https://codeforces.com/contest/2101/submission/403362333
// Language: Java 21
// Submitted: 2026-12-23T14:29:52.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    static int[] reach(int[] a) {
        int n = a.length;
        int[] result = new int[n];
        int[] small = new int[n];
        int[] big = new int[n];
        int smallSize = 0;
        int bigSize = 0;
        int p = 0;
        for (int y = 0; y < n; y++) {
            while (smallSize > 0 && a[small[smallSize - 1]] > a[y]) {
                smallSize--;
            }
            while (bigSize > 0 && a[big[bigSize - 1]] < a[y]) {
                bigSize--;
            }
            if (smallSize > 0 && bigSize > 0) {
                int q = Math.min(small[smallSize - 1], big[bigSize - 1]);
                while (p <= q) {
                    result[p] = y - 1;
                    p++;
                }
            }
            small[smallSize] = y;
            smallSize++;
            big[bigSize] = y;
            bigSize++;
        }
        while (p < n) {
            result[p] = n - 1;
            p++;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] reversed = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                reversed[i] = a[n - 1 - i];
            }
            int[] right = reach(a);
            int[] mirror = reach(reversed);
            int[] left = new int[n];
            for (int i = 0; i < n; i++) {
                left[i] = n - 1 - mirror[n - 1 - i];
            }
            long answer = 0;
            int k = 0;
            for (int l = 0; l < n; l++) {
                while (k + 1 < n && left[k + 1] <= l) {
                    k++;
                }
                answer = answer + right[k] - l + 1;
            }
            System.out.println(answer);
            t--;
        }
    }
}
