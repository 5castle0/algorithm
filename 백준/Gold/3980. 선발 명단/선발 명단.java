import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int[][] stat;
    static int[] position;
    static int ans;
    static int temp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine());
        StringTokenizer st;

        while (t-- > 0) {
            stat = new int[11][11];
            position = new int[11];
            Arrays.fill(position, -1);
            ans = 0;
            temp = 0;

            for (int i = 0; i < 11; i++) {
                st = new StringTokenizer(br.readLine());

                for (int j = 0; j < 11; j++) {
                    stat[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            dfs(0);
            bw.write(ans + "\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    private static void dfs(int x) { // x는 선수번호
        if (x == 11) {
            ans = Math.max(ans, temp);
            return;
        }

        for (int j = 0; j < 11; j++) {
            if (stat[x][j] != 0 && position[j] == -1) {
                position[j] = x;
                temp += stat[x][j];
                dfs(x + 1);
                position[j] = -1;
                temp -= stat[x][j];
            }
        }
    }
}