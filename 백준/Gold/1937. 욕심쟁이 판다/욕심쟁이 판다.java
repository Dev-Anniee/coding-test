
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] map = new int[n][n];
        int[][] dp = new int[n][n];

        PriorityQueue<int[]> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[2],a[2])
        );

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                map[i][j] = sc.nextInt();
                dp[i][j] = 1;
                q.offer(new int[]{i,j,map[i][j]});
            }
        }

        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= n || ny < 0 || ny >= n)
                    continue;

                if (map[nx][ny] > map[x][y])
                    dp[x][y] = Math.max(dp[x][y], dp[nx][ny] + 1);
            }
        }

        int answer = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (answer < dp[i][j])
                    answer = dp[i][j];
            }
        }

        System.out.println(answer);
    }
}
