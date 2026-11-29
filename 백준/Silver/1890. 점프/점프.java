import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        long [][] dp = new long[n][n];
        dp[0][0] = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == n - 1 && j == n - 1) break;

                int x = arr[i][j];

                if (j + x < n) {
                    dp[i][j + x] += dp[i][j];
                }

                if (i + x < n) {
                    dp[i + x][j] += dp[i][j];
                }
            }
        }

        bw.write(String.valueOf(dp[n - 1][n - 1]));
        bw.flush();
        bw.close();
        br.close();
    }
}