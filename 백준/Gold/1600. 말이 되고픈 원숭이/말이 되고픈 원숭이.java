import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int K = sc.nextInt();
        int W = sc.nextInt();
        int H = sc.nextInt();

        int[][] grid = new int[H][W];
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                grid[y][x] = sc.nextInt();
            }
        }

        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        int[] hx = {-2, -1, 1, 2, 2, 1, -1, -2};
        int[] hy = {-1, -2, -2, -1, 1, 2, 2, 1};

        int[][][] dist = new int[H][W][K + 1];
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                Arrays.fill(dist[y][x], -1);
            }
        }

        // {y, x, 남은 K}
        Queue<int[]> q = new LinkedList<>();
        dist[0][0][K] = 0;
        q.offer(new int[]{0, 0, K});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int y = cur[0];
            int x = cur[1];
            int remK = cur[2];

            if (y == H - 1 && x == W - 1) {
                System.out.println(dist[y][x][remK]);
                return;
            }

            // 1. 기본 이동 (4방향)
            for (int i = 0; i < 4; i++) {
                int ny = y + dy[i];
                int nx = x + dx[i];
                if (ny < 0 || ny >= H || nx < 0 || nx >= W || grid[ny][nx] == 1) continue;
                if (dist[ny][nx][remK] == -1) {
                    dist[ny][nx][remK] = dist[y][x][remK] + 1;
                    q.offer(new int[]{ny, nx, remK});
                }
            }

            // 2. 말 이동 (8방향)
            if (remK > 0) {
                for (int i = 0; i < 8; i++) {
                    int ny = y + hy[i];
                    int nx = x + hx[i];
                    if (ny < 0 || ny >= H || nx < 0 || nx >= W || grid[ny][nx] == 1) continue;
                    if (dist[ny][nx][remK - 1] == -1) {
                        dist[ny][nx][remK - 1] = dist[y][x][remK] + 1;
                        q.offer(new int[]{ny, nx, remK - 1});
                    }
                }
            }
        }

        System.out.println(-1);
    }
}