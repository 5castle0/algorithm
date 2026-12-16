import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();

        long[] dp = new long[4];
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == 'D') {
                dp[0]++;
            } else if (c == 'K') {
                dp[1] += dp[0];
            } else if (c == 'S') {
                dp[2] += dp[1];
            } else if (c == 'H') {
                dp[3] += dp[2];
            }
        }

        bw.write(String.valueOf(dp[3]));

        bw.flush();
        bw.close();
        br.close();
    }
}