import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        char[][] map = new char[n][m];
        int startX = -1, startY = -1; // 도연이의 위치 초기화 

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            for (int j = 0; j < m; j++) {
                map[i][j] = line.charAt(j);
                if (map[i][j] == 'I') {
                    startX = i;
                    startY = j;
                }
            }
        }

        // 방향은 동서남북
        int[] dx = {0,0,-1,1};
        int[] dy = {1,-1,0,0};
        int result = 0;
        
        Queue<int[]> q = new LinkedList<>();
        map[startX][startY] = 'X';
        q.offer(new int[]{startX,startY});
        
        while(!q.isEmpty()){
            int[] cur = q.poll();
            for(int i=0; i<4; i++){
                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];

                if(nx < 0 || nx >= n || ny < 0 || ny >= m || map[nx][ny] =='X')
                    continue;

                if(map[nx][ny] =='P')
                    result++;
                
                map[nx][ny] = 'X'; // 방문 처리
                q.offer(new int[]{nx,ny});
            }
        }
        
        System.out.println(result==0?"TT":result);
        
    }
}