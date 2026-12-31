// Codeforces: https://codeforces.com/contest/2294/D
// Problem: Drama
// Submission: https://codeforces.com/contest/2294/submission/400991657
// Language: Java 21
// Submitted: 2026-12-05T15:33:26.000Z
// Rating: 1700
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        final int INF = 1000000000;
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int present = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                present |= a[i];
            }

            int best = INF;
            for (int b = 0; b < 7; b++) {
                int w = 1 << (6 - b);
                int[] cnt = new int[w];
                int fCount = 0, nonF = 0, s0 = 0;
                for (int i = 0; i < n; i++) {
                    if (((a[i] >> b) & 1) == 1) {
                        fCount++;
                        s0 |= a[i] >> (b + 1);
                    } else {
                        cnt[a[i] >> (b + 1)]++;
                        nonF++;
                    }
                }
                if (fCount == 0 || fCount >= best) continue;

                int need = present >> (b + 1);
                if (need == 0) {
                    if (nonF > 0) best = Math.min(best, fCount);
                    continue;
                }

                int[] dp = new int[w * w];
                java.util.Arrays.fill(dp, INF);
                dp[s0 * w] = 0;

                for (int m = 0; m < w; m++) {
                    if (cnt[m] == 0) continue;
                    int[] nd = new int[w * w];
                    java.util.Arrays.fill(nd, INF);
                    for (int s = 0; s < w; s++) {
                        for (int c = 0; c < w; c++) {
                            int d = dp[s * w + c];
                            if (d >= INF) continue;
                            int idx1 = s * w + (c | m);
                            if (d < nd[idx1]) nd[idx1] = d;
                            int idx2;
                            if (cnt[m] == 1) {
                                idx2 = (s | m) * w + c;
                            } else {
                                idx2 = (s | m) * w + (c | m);
                            }
                            if (d + 1 < nd[idx2]) nd[idx2] = d + 1;
                        }
                    }
                    dp = nd;
                }

                for (int s = 0; s < w; s++) {
                    for (int c = 0; c < w; c++) {
                        int d = dp[s * w + c];
                        if (d < INF && (s & need) == need && (c & need) == need) {
                            best = Math.min(best, fCount + d);
                        }
                    }
                }
            }

            if (best >= INF) {
                System.out.println(0);
            } else {
                System.out.println(n - best);
            }
        }
    }
}
