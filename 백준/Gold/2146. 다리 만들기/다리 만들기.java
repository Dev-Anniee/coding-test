import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    static int N;
    static int[][] map;
    static final int[] dr = {-1, 1, 0, 0};
    static final int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        map = new int[N][N];

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                map[r][c] = sc.nextInt();
            }
        }

        // 1단계: 섬마다 고유 번호(2, 3, 4, ...) 붙이기
        int islandId = 2;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (map[r][c] == 1) {
                    markIsland(r, c, islandId);
                    islandId++;
                }
            }
        }

        // 2단계: 각 섬에서 바다(0)를 건너 다른 섬에 닿는 최단 거리 계산
        int answer = Integer.MAX_VALUE;
        for (int id = 2; id < islandId; id++) {
            int dist = shortestBridgeFrom(id);
            if (dist < answer) {
                answer = dist;
            }
        }

        System.out.println(answer);
        sc.close();
    }

    static void markIsland(int startR, int startC, int islandId) {
        Queue<int[]> q = new ArrayDeque<>();
        map[startR][startC] = islandId;
        q.offer(new int[]{startR, startC});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
                if (map[nr][nc] != 1) continue;

                map[nr][nc] = islandId;
                q.offer(new int[]{nr, nc});
            }
        }
    }

    static int shortestBridgeFrom(int islandId) {
        int[][] dist = new int[N][N];
        for (int r = 0; r < N; r++) {
            Arrays.fill(dist[r], -1);
        }

        Queue<int[]> q = new ArrayDeque<>();

        // 현재 섬의 모든 칸을 시작점으로 큐에 넣기 (거리 0)
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (map[r][c] == islandId) {
                    dist[r][c] = 0;
                    q.offer(new int[]{r, c});
                }
            }
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
                if (dist[nr][nc] != -1) continue;

                // 다른 섬을 만난 순간: 지금까지 건넌 바다 칸 수 = dist[r][c]
                if (map[nr][nc] != 0 && map[nr][nc] != islandId) {
                    return dist[r][c];
                }

                // 바다(0)인 경우 다리를 한 칸 연장
                if (map[nr][nc] == 0) {
                    dist[nr][nc] = dist[r][c] + 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return Integer.MAX_VALUE;
    }
}