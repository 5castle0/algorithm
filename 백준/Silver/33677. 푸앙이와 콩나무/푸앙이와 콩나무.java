import java.io.*;
import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        boolean[] visited = new boolean[n + 1];
        Queue<Info> queue = new LinkedList<>();
        if (n != 0) {
            queue.add(new Info(1, 1, 1));
        }

        int ansDay = Integer.MAX_VALUE;
        int ansWater = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {
            Info now = queue.remove();
            visited[now.len] = true;

            if (now.len == n && now.day <= ansDay) {
                ansDay = now.day;
                ansWater = Math.min(ansWater, now.water);
            }

            if (now.len + 1 <= n && !visited[now.len + 1]) {
                queue.add(new Info(now.day + 1, now.water + 1, now.len + 1));
            }

            if (now.len * 3 <= n && !visited[now.len * 3]) {
                queue.add(new Info(now.day + 1, now.water + 3, now.len * 3));
            }

            if ((long) now.len * now.len <= n && !visited[now.len * now.len]) {
                queue.add(new Info(now.day + 1, now.water + 5, now.len * now.len));
            }
        }

        if (n == 0) {
            bw.write("0 0");
        } else {
            bw.write(ansDay + " " + ansWater);
        }

        bw.flush();
        bw.close();
        br.close();
    }

    static class Info {
        int day;
        int water;
        int len;

        public Info(int day, int water, int len) {
            this.day = day;
            this.water = water;
            this.len = len;
        }
    }
}