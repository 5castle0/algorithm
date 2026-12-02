import java.io.*;
import java.util.*;

// 33905
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] graph = new ArrayList[n + 2];
        for (int i = 1; i <= n + 1; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph[u].add(v);
            graph[v].add(u);
        }

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < k; i++) {
            int left = Integer.parseInt(st.nextToken());
            graph[left].clear();
        }

        boolean[] visited = new boolean[n + 2];
        int ans = 0;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        visited[1] = true;
        while (!queue.isEmpty()) {
            int now = queue.remove();

            for (int i : graph[now]) {
                if (!visited[i] && !graph[i].isEmpty()) {
                    queue.add(i);
                    visited[i] = true;
                    ans++;
                }
            }
        }

        bw.write(String.valueOf(ans));
        bw.flush();
        bw.close();
        br.close();
    }
}