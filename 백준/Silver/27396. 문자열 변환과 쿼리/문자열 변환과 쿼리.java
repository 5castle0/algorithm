import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        String str = st.nextToken();
        int n = Integer.parseInt(st.nextToken());

        while (n-- > 0) {
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());

            if (x == 2) {
                bw.write(str + "\n");
            } else {
                String a = st.nextToken();
                String b = st.nextToken();

                str = str.replace(a, b);
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}