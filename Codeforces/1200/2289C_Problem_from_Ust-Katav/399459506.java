// Codeforces: https://codeforces.com/contest/2289/C
// Problem: Problem from Ust-Katav
// Submission: https://codeforces.com/contest/2289/submission/399459506
// Language: Java 21
// Submitted: 2026-11-22T09:47:16.000Z
// Rating: 1200
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int yanhee = sc.nextInt();
            int[] taper = new int[yanhee + 2];
            for (int i = 1; i <= yanhee; i++) {
                taper[i] = sc.nextInt();
            }

            int[] reira = new int[yanhee + 2];
            int[] ojaas = new int[yanhee + 2];
            int[] stack = new int[yanhee + 2];
            int top = 0;

            for (int i = 1; i <= yanhee; i++) {
                while (top > 0 && taper[stack[top - 1]] > taper[i]) top--;
                reira[i] = top == 0 ? 0 : stack[top - 1];
                stack[top++] = i;
            }

            top = 0;
            for (int i = yanhee; i >= 1; i--) {
                while (top > 0 && taper[stack[top - 1]] > taper[i]) top--;
                ojaas[i] = top == 0 ? yanhee + 1 : stack[top - 1];
                stack[top++] = i;
            }

            long ishhim = 0;
            for (int i = 1; i <= yanhee; i++) {
                long tae = i - reira[i] - 1;
                long rack = ojaas[i] - i - 1;
                if (Math.min(tae, rack) == 0) ishhim += tae + rack + 1;
                else ishhim += 2;
            }
            System.out.println(ishhim);
        }
    }
}
