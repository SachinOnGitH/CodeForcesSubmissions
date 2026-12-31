// Codeforces: https://codeforces.com/contest/2272/D
// Problem: Connecting the Conflicts
// Submission: https://codeforces.com/contest/2272/submission/396171242
// Language: Java 21
// Submitted: 2026-10-26T16:22:43.000Z
// Rating: 1700
import java.io.*;
public class Main {
    static StreamTokenizer reader = new StreamTokenizer(new BufferedInputStream(System.in, 1 << 16));
    static int readInt() throws IOException {
        reader.nextToken();
        return (int) reader.nval;
    }
    public static void main(String[] args) throws IOException {
        int testCases = readInt();
        StringBuilder answer = new StringBuilder();
        while (testCases-- > 0) {
            int treeCount = readInt();
            int hubChut = 0;
            int hubBadichut = 0;
            for (int tree = 1; tree <= treeCount; tree++) {
                int size = readInt();
                int[] degree = new int[size + 1];
                int[] neighbourXor = new int[size + 1];
                for (int edge = 1; edge < size; edge++) {
                    int a = readInt();
                    int b = readInt();
                    degree[a]++;
                    degree[b]++;
                    neighbourXor[a] ^= b;
                    neighbourXor[b] ^= a;
                }
                if (hubChut == 0 && size > 1) {
                    int leaf = 1;
                    while (degree[leaf] != 1) {
                        leaf++;
                    }
                    hubChut = tree;
                    hubBadichut = neighbourXor[leaf];
                }
            }
            if (hubChut == 0) {
                hubChut = 1;
                hubBadichut = 1;
            }
            for (int tree = 1; tree <= treeCount; tree++) {
                if (tree != hubChut) {
                    answer.append(tree).append(" 1 ")
                            .append(hubChut).append(" ").append(hubBadichut).append("\n");
                }
            }
        }
        System.out.print(answer);
    }
}
