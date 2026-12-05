import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        String temp = st.nextToken();
        char[] str = temp.toCharArray();

        //        System.out.println((int) 'A'); // 65
        //        System.out.println((int) 'z'); // 122
        Character[] change = new Character[128];
        for (int i = 65; i <= 122; i++) {
            change[i] = (char) i;
        }

        int n = Integer.parseInt(st.nextToken());
        char[] output = new char[str.length];
        while (n-- > 0) {
            st = new StringTokenizer(br.readLine());

            int inst = Integer.parseInt(st.nextToken());

            if (inst == 1) {
                char a = st.nextToken().charAt(0);
                char b = st.nextToken().charAt(0);

                for (int i = 65; i <= 122; i++) {
                    if (change[i] == a) change[i] = b;
                }
            } else {
                for (int i = 0; i < str.length; i++) {
                    char x = str[i];

                    output[i] = change[(int) x];
                }

                bw.write(output);
                bw.write("\n");
            }
        }
        
        bw.flush();
        bw.close();
        br.close();
    }
}