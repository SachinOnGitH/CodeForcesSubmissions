// Codeforces: https://codeforces.com/contest/2138/B
// Problem: Antiamuny Wants to Learn Swap
// Submission: https://codeforces.com/contest/2138/submission/403185790
// Language: Java 21
// Submitted: 2026-12-22T13:05:40.000Z
// Rating: 1900
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter("\\A");
        String s = sc.next();
        int len = s.length();
        int[] data = new int[len / 2 + 2];
        int cntNums = 0;
        int p = 0;
        while (p < len) {
            if (s.charAt(p) >= '0') {
                int v = 0;
                while (p < len && s.charAt(p) >= '0') {
                    v = v * 10 + (s.charAt(p) - '0');
                    p++;
                }
                data[cntNums++] = v;
            } else {
                p++;
            }
        }
        int pos = 0;
        char[] out = new char[2000010];
        int op = 0;
        int t = data[pos++];
        while (t-- > 0) {
            int n = data[pos++];
            int q = data[pos++];
            int[] a = new int[n + 2];
            for (int i = 1; i <= n; i++) a[i] = data[pos++];
            int[] L = new int[n + 2];
            int[] R = new int[n + 2];
            int[] stack = new int[n + 2];
            int top = 0;
            for (int i = 1; i <= n; i++) {
                while (top > 0 && a[stack[top - 1]] < a[i]) top--;
                if (top > 0) L[i] = stack[top - 1];
                else L[i] = 0;
                stack[top++] = i;
            }
            top = 0;
            for (int i = n; i >= 1; i--) {
                while (top > 0 && a[stack[top - 1]] > a[i]) top--;
                if (top > 0) R[i] = stack[top - 1];
                else R[i] = n + 1;
                stack[top++] = i;
            }
            int[] best = new int[n + 3];
            for (int i = 0; i < n + 3; i++) best[i] = n + 1;
            for (int j = 1; j <= n; j++) {
                if (L[j] >= 1 && R[j] <= n) {
                    if (R[j] < best[L[j]]) best[L[j]] = R[j];
                }
            }
            for (int x = n - 1; x >= 1; x--) {
                if (best[x + 1] < best[x]) best[x] = best[x + 1];
            }
            while (q-- > 0) {
                int l = data[pos++];
                int r = data[pos++];
                if (best[l] <= r) {
                    out[op++] = 'N';
                    out[op++] = 'O';
                    out[op++] = '\n';
                } else {
                    out[op++] = 'Y';
                    out[op++] = 'E';
                    out[op++] = 'S';
                    out[op++] = '\n';
                }
            }
        }
        System.out.print(new String(out, 0, op));
    }
}
