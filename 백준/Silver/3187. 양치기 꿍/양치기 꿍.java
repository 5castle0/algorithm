import java.io.*;
import java.util.StringTokenizer;

public class Main {

    static int r, c;
    static char[][] map;
    static boolean[][] visited;
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};
    static int temp1, temp2;
    static int sheep, wolf;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        map = new char[r][c];
        visited = new boolean[r][c];

        for (int i = 0; i < r; i++) {
            String line = br.readLine();
            for (int j = 0; j < c; j++) {
                map[i][j] = line.charAt(j);
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (!visited[i][j]) {
                    temp1 = 0; // 늑대
                    temp2 = 0; // 양
                    dfs(i, j);

                    if(temp1 >= temp2){
                        wolf += temp1;
                    }else{
                        sheep += temp2;
                    }
                }
            }
        }

        bw.write(sheep+" "+wolf);
        bw.flush();
        bw.close();
        br.close();
    }

    private static void dfs(int y, int x) {
        visited[y][x] = true;

        char ch = map[y][x];
        if(ch=='#'){
            return;
        }else if(ch=='v'){
            temp1++;
        }else if(ch=='k'){
            temp2++;
        }

        for (int i = 0; i < 4; i++) {
            int cy = y + dy[i];
            int cx = x + dx[i];

            if (0 <= cy && cy < r && 0 <= cx && cx < c) {
                if(!visited[cy][cx]){
                    dfs(cy, cx);
                }
            }
        }
    }
}