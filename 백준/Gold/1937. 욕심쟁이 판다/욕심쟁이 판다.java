import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        int answer = 0;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        int[][] cells = new int[n * n][3]; // {대나무양, r, c}

        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                arr[i][j] = val;
                cells[idx][0] = val;
                cells[idx][1] = i;
                cells[idx][2] = j;
                idx++;
            }
        }

        Arrays.sort(cells, (a, b) -> Integer.compare(b[0], a[0]));

        int[][] memo = new int[n][n];
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < cells.length; i++) {
            int val = cells[i][0];
            int r = cells[i][1];
            int c = cells[i][2];

            int best = 1;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (0 <= nr && nr < n && 0 <= nc && nc < n && arr[nr][nc] > val) {
                    best = Math.max(best, 1 + memo[nr][nc]);
                }
            }

            memo[r][c] = best;
            answer = Math.max(answer, best);
        }

        System.out.println(answer);
    }
}