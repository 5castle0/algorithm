import java.io.*;
import java.util.StringTokenizer;

// 21758
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        int[] honey = new int[n + 1];
        int[] arr = new int[n + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            honey[i] = Integer.parseInt(st.nextToken());
            arr[i] = arr[i - 1] + honey[i];
        }

        int ans = Integer.MIN_VALUE;

        /*
            case a : 통 - 벌 - 벌
            case b : 벌 - 통 - 벌
            case c : 벌 - 벌 - 통
         */
        for (int i = 2; i < n; i++) {
            int a = arr[i - 1] + (arr[n - 1] - honey[i]);
            int b = (arr[i] - honey[1]) + (arr[n - 1] - arr[i - 1]);
            int c = (arr[n] - honey[1] - honey[i]) + (arr[n] - arr[i]);

            ans = Math.max(ans, Math.max(a, Math.max(b, c)));
        }

        bw.write(String.valueOf(ans));
        bw.flush();
        bw.close();
        br.close();
    }
}