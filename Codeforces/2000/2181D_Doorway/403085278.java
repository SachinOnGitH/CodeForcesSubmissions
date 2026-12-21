// Codeforces: https://codeforces.com/contest/2181/D
// Problem: Doorway
// Submission: https://codeforces.com/contest/2181/submission/403085278
// Language: Java 21
// Submitted: 2026-12-21T15:34:41.000Z
// Rating: 2000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] G = new long[n];
        int[] off = new int[n + 1];
        long[] Lv = new long[400005];
        long[] Rv = new long[400005];
        int M = 0;
        long minG = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int k = sc.nextInt();
            long a = sc.nextLong();
            long b = sc.nextLong();
            off[i] = M;
            long run = 0;
            Lv[M++] = a;
            for (int j = 0; j < k; j++) {
                run += sc.nextLong();
                Lv[M++] = a + run;
            }
            G[i] = b - a - run;
            if (G[i] < minG) minG = G[i];
            for (int g = off[i]; g < M; g++) Rv[g] = Lv[g] + G[i];
        }
        off[n] = M;

        int[] sortedL = new int[M];
        int[] sortedR = new int[M];
        long[] arr = new long[M];
        long[] tmp = new long[M];
        for (int pass = 0; pass < 2; pass++) {
            for (int g = 0; g < M; g++) {
                if (pass == 0) arr[g] = Lv[g] * 1048576L + g;
                else arr[g] = Rv[g] * 1048576L + g;
            }
            for (int size = 1; size < M; size *= 2) {
                for (int left = 0; left < M; left += 2 * size) {
                    int mid = Math.min(left + size, M);
                    int right = Math.min(left + 2 * size, M);
                    int x = left, y = mid, z = left;
                    while (x < mid && y < right) {
                        if (arr[x] <= arr[y]) tmp[z++] = arr[x++];
                        else tmp[z++] = arr[y++];
                    }
                    while (x < mid) tmp[z++] = arr[x++];
                    while (y < right) tmp[z++] = arr[y++];
                }
                for (int g = 0; g < M; g++) arr[g] = tmp[g];
            }
            for (int g = 0; g < M; g++) {
                int id = (int) (arr[g] & 1048575L);
                if (pass == 0) sortedL[g] = id;
                else sortedR[g] = id;
            }
        }

        boolean[] isS = new boolean[M];
        boolean[] isE = new boolean[M];
        long low = 0, high = minG;
        while (low < high) {
            long w = (low + high + 1) / 2;
            for (int g = 0; g < M; g++) {
                isS[g] = false;
                isE[g] = false;
            }
            for (int i = 0; i < n; i++) {
                long D = G[i] - w;
                int p = off[i];
                while (p < off[i + 1]) {
                    int q = p;
                    while (q + 1 < off[i + 1] && Lv[q + 1] <= Lv[q] + D) q++;
                    isS[p] = true;
                    isE[q] = true;
                    p = q + 1;
                }
            }
            int x = 0, y = 0, cur = 0;
            boolean ok = false;
            while (x < M) {
                while (x < M && !isS[sortedL[x]]) x++;
                if (x == M) break;
                while (y < M && !isE[sortedR[y]]) y++;
                long A = Lv[sortedL[x]];
                long E = Rv[sortedR[y]] - w;
                if (A <= E) {
                    cur++;
                    if (cur >= n) {
                        ok = true;
                        break;
                    }
                    x++;
                } else {
                    cur--;
                    y++;
                }
            }
            if (ok) low = w;
            else high = w - 1;
        }
        System.out.println(low);
    }
}
