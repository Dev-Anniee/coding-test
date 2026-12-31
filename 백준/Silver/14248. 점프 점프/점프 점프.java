import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] jump = new int[n+1];

        for(int i=1; i<=n; i++){
            jump[i] = sc.nextInt();
        }
        
        int start = sc.nextInt();
        int[] dc = {-1,1};
        boolean[] visited = new boolean[n+1];
        Queue<Integer> q = new ArrayDeque<>();
        
        q.offer(start);
        visited[start] = true;
        int answer = 1;
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int i=0; i<2; i++){
                int nc = cur + jump[cur]* dc[i];
                if(nc < 1 || nc > n || visited[nc])
                    continue;
                visited[nc] = true;
                q.offer(nc);
                answer++;
            }
        }
        System.out.println(answer);
    }
}