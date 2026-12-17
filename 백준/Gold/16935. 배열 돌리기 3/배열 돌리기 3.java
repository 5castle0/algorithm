import java.io.*;
import java.util.StringTokenizer;

// 16935
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(br.readLine());
        while (st.hasMoreTokens()) {
            int x = Integer.parseInt(st.nextToken());

            int[][] copy = new int[n][m];

            switch (x) {
                case 1:
                    for (int i = 0; i < n; i++) {
                        copy[n - i - 1] = arr[i];
                    }
                    arr = copy;
                    break;

                case 2:
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < m; j++) {
                            copy[i][j] = arr[i][m - j - 1];
                        }
                    }
                    arr = copy;
                    break;

                case 3:
                    copy = new int[m][n];
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < m; j++) {
                            copy[j][n - i - 1] = arr[i][j];
                        }
                    }
                    arr = copy;
                    int temp = n;
                    n = m;
                    m = temp;
                    break;

                case 4:
                    copy = new int[m][n];
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < m; j++) {
                            copy[m - j - 1][i] = arr[i][j];
                        }
                    }
                    arr = copy;
                    temp = n;
                    n = m;
                    m = temp;
                    break;

                case 5:
                    int newY = n / 2;
                    int newX = m / 2;

                    // group1
                    for (int i = 0; i < newY; i++) {
                        for (int j = 0; j < newX; j++) {
                            copy[i][j + newX] = arr[i][j];
                        }
                    }

                    // group2
                    for (int i = 0; i < newY; i++) {
                        for (int j = newX; j < m; j++) {
                            copy[i + newY][j] = arr[i][j];
                        }
                    }

                    // group3
                    for (int i = newY; i < n; i++) {
                        for (int j = newX; j < m; j++) {
                            copy[i][j - newX] = arr[i][j];
                        }
                    }

                    // group4
                    for (int i = newY; i < n; i++) {
                        for (int j = 0; j < newX; j++) {
                            copy[i - newY][j] = arr[i][j];
                        }
                    }

                    arr = copy;
                    break;

                case 6:
                    newY = n / 2;
                    newX = m / 2;

                    // group1
                    for (int i = 0; i < newY; i++) {
                        for (int j = 0; j < newX; j++) {
                            copy[i + newY][j] = arr[i][j];
                        }
                    }

                    // group2
                    for (int i = 0; i < newY; i++) {
                        for (int j = newX; j < m; j++) {
                            copy[i][j - newX] = arr[i][j];
                        }
                    }

                    // group3
                    for (int i = newY; i < n; i++) {
                        for (int j = newX; j < m; j++) {
                            copy[i - newY][j] = arr[i][j];
                        }
                    }

                    // group4
                    for (int i = newY; i < n; i++) {
                        for (int j = 0; j < newX; j++) {
                            copy[i][j + newX] = arr[i][j];
                        }
                    }

                    arr = copy;
                    break;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                bw.write(arr[i][j] + " ");
            }
            bw.write("\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }
}