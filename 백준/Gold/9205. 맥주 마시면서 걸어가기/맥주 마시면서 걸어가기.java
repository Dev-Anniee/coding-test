import java.util.*;
// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        // 상근이네 집에서 출발 -> (맥주 한 박스 20개) 50m에 한 병 필수 -> 편의점 찬스 (빈 병 버리고 새 맥주병 구매 가능 20개까지) -> 목표 지점까지 가능?
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            int[][] place = new int[n+2][2];

            //0 : 집, 1~n : 편의점, n+1 : 목적지 
            for(int j=0; j<n+2; j++){
                place[j][0] = sc.nextInt();
                place[j][1] = sc.nextInt();
            }

            boolean[] visited = new boolean[n+2];
            Queue<Integer> q = new LinkedList<>();
            q.add(0);
            visited[0] = true;

            boolean canGo = false;
            while(!q.isEmpty()){
                int cur = q.poll();
                if(cur == n+1){
                    canGo = true;
                    break;
                }

                for(int j=1; j<n+2; j++){
                    if(!visited[j]){
                        int dist = Math.abs(place[cur][0]-place[j][0])+ Math.abs(place[cur][1]-place[j][1]);

                        if(dist<=1000){
                            visited[j]= true;
                            q.offer(j);
                        }    
                    }
                }
            }
            System.out.println(canGo?"happy":"sad");
        }
    }
}