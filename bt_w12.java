
import java.util.Arrays;

class Main {

    static final int INF = 999999;

    static void floyd(int[][] d, int[][] p, int n) {

        for (int i = 0; i < n; i++) {
            Arrays.fill(p[i], -1);
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (d[i][k] != INF && d[k][j] != INF
                            && d[i][k] + d[k][j] < d[i][j]) {

                        d[i][j] = d[i][k] + d[k][j];
                        p[i][j] = k;
                    }
                }
            }
        }
    }

    static void trace(int i, int j, int[][] p) {
        int k = p[i][j];

        if (k == -1) return;

        trace(i, k, p);
        System.out.print((k + 1) + " ");
        trace(k, j, p);
    }

    public static void main(String[] args) {

        int n = 4;

        int[][] d = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };

        int[][] p = new int[n][n];

        floyd(d, p, n);

        System.out.println("Ma tran khoang cach ngan nhat:");

        for (int[] row : d) {
            for (int x : row) {
                System.out.print((x == INF ? "INF" : x) + "\t");
            }
            System.out.println();
        }

        System.out.println("Duong di tu 1 den 4:");

        System.out.print("1 ");
        trace(0, 3, p);
        System.out.println("4");
    }
}
