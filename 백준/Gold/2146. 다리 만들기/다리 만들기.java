import java.util.*;

// The main method must be in a class named "Main".
class Main {
    static int n;
    static int[][] grid;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int island = 2;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    markIsland(i, j, island++);
                }
            }
        }

        int answer = Integer.MAX_VALUE;
        for (int id = 2; id < island; id++) {
            int dist = shortestBridge(id);
            answer = Math.min(dist, answer);
        }

        System.out.println(answer);
    }

    static int shortestBridge(int id) {
        int[][] dist = new int[n][n];
        for (int r = 0; r < n; r++) {
            Arrays.fill(dist[r], -1);
        }

        Queue<int[]> q = new LinkedList<>();
        // 현재 섬의 모든 칸을 시작점 큐에 넣기
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == id) {
                    dist[r][c] = 0;
                    q.offer(new int[]{r, c});
                }
            }
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
                if (dist[nr][nc] != -1) continue;

                // 다른 섬에 닿으면 지금까지 건넌 바다 칸 수 반환
                if (grid[nr][nc] != 0 && grid[nr][nc] != id) {
                    return dist[r][c];
                }

                // 바다(0)면 다리 길이 1 증가 후 확장
                if (grid[nr][nc] == 0) {
                    dist[nr][nc] = dist[r][c] + 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return Integer.MAX_VALUE;
    }

    static void markIsland(int r, int c, int island) {
        Queue<int[]> q = new LinkedList<>();
        grid[r][c] = island;
        q.offer(new int[]{r, c});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int cr = cur[0];
            int cc = cur[1];

            for (int i = 0; i < 4; i++) {
                int nr = cr + dr[i];
                int nc = cc + dc[i];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n || grid[nr][nc] != 1) {
                    continue;
                }

                grid[nr][nc] = island;
                q.offer(new int[]{nr, nc});
            }
        }
    }
}