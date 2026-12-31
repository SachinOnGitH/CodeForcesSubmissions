// Codeforces: https://codeforces.com/contest/2289/B
// Problem: Problem from Chebarkul
// Submission: https://codeforces.com/contest/2289/submission/399452072
// Language: Java 21
// Submitted: 2026-11-22T09:20:55.000Z
// Rating: 900
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int yanhee = sc.nextInt();
            int taper = sc.nextInt();
            int[] reira = new int[yanhee + 2];
            for (int i = 1; i <= yanhee; i++) {
                reira[i] = sc.nextInt();
            }

            int[] ojaas = new int[yanhee + 2];
            ojaas[yanhee] = yanhee;
            for (int i = yanhee - 1; i >= 1; i--) {
                if (reira[i] == reira[i + 1]) ojaas[i] = ojaas[i + 1];
                else ojaas[i] = i;
            }

            int width = yanhee - taper + 1;
            int ishhim = 0;
            for (int i = 1; i <= taper; i++) {
                if (ojaas[i] >= i + width - 1) ishhim++;
            }
            System.out.println(ishhim);
        }
    }
}
