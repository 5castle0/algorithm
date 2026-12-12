import java.io.*;
import java.util.StringTokenizer;

// 12979
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int w = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());
        int a = Integer.parseInt(st.nextToken());

        int ans = Integer.MAX_VALUE;

        for (int i = 1; i <= Math.sqrt(a); i++) {
            if (a % i == 0) {
                int j = a / i;

                if (i <= w && j <= h) {
                    ans = getAns(w, h, ans, j, i);
                }

                if (j <= w && i <= h) {
                    ans = getAns(w, h, ans, i, j);
                }
            }
        }

        if (ans == Integer.MAX_VALUE) {
            bw.write("-1");
        } else {
            bw.write(String.valueOf(ans));
        }
        bw.flush();
        bw.close();
        br.close();
    }

    private static int getAns(int w, int h, int ans, int i, int j) {
        int count = 0;

        int tempW = w;
        int tempH = h;

        while (tempW > j) {
            tempW = (tempW + 1) / 2;
            count++;
        }

        while (tempH > i) {
            tempH = (tempH + 1) / 2;
            count++;
        }

        ans = Math.min(ans, count);
        return ans;
    }
}