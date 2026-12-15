import java.io.*;

// 1058
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        boolean[][] friend = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            for (int j = 0; j < n; j++) {
                char c = s.charAt(j);
                friend[i][j] = c == 'Y';
                friend[j][i] = c == 'Y';
            }
        }

        int[] count = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                if (friend[i][j]) {
                    count[i]++;
                } else {
                    for (int k = 0; k < n; k++) {
                        if (friend[i][k] && friend[j][k]) {
                            count[i]++;
                            break;
                        }
                    }
                }
            }
        }

        int ans = 0;
        for (int i : count) {
            ans = Math.max(ans, i);
        }

        bw.write(String.valueOf(ans));
        bw.flush();
        bw.close();
        br.close();
    }
}