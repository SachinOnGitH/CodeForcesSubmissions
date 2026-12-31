// Codeforces: https://codeforces.com/contest/2283/C
// Problem: Big XOR
// Submission: https://codeforces.com/contest/2283/submission/397372496
// Language: Java 21
// Submitted: 2026-11-04T15:34:46.000Z
// Rating: 1300
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int sigma = 32 - Integer.numberOfLeadingZeros(n);

            int[] skibidi = new int[sigma + 1];
            int[] rizz = new int[sigma + 1];
            int[] sus = new int[sigma + 2];
            int gyatt = 0;
            int ohio = 0;

            for (int i = 1; i <= n; i++) {
                ohio ^= i;
                int cooked = i ^ (2 * i);
                int fanumTax = 0;
                for (int b = sigma; b >= 0; b--) {
                    if ((cooked >> b & 1) == 0) continue;
                    if (skibidi[b] == 0) {
                        skibidi[b] = cooked;
                        rizz[b] = fanumTax | (1 << gyatt);
                        sus[gyatt] = i;
                        gyatt++;
                        break;
                    }
                    cooked ^= skibidi[b];
                    fanumTax ^= rizz[b];
                }
            }

            int[] sheesh = new int[n + 1];
            int goat = (1 << (sigma + 1)) - 2;

            for (int mewing = goat; mewing <= goat + 1; mewing++) {
                int bruh = ohio ^ mewing;
                int fanumTax = 0;
                for (int b = sigma; b >= 0; b--) {
                    if ((bruh >> b & 1) == 0) continue;
                    if (skibidi[b] == 0) break;
                    bruh ^= skibidi[b];
                    fanumTax ^= rizz[b];
                }
                if (bruh == 0) {
                    for (int j = 0; j < gyatt; j++) {
                        if ((fanumTax >> j & 1) == 1) sheesh[sus[j]] = 1;
                    }
                    break;
                }
            }

            for (int i = 1; i <= n; i++) {
                sb.append(sheesh[i]);
                sb.append(i == n ? "\n" : " ");
            }
        }
        System.out.print(sb);
    }
}
