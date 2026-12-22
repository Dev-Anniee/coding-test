import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for(int i=0; i<t; i++){
        int n = sc.nextInt();
           int[][] location = new int[n+2][2]; 
                for(int j=0; j<n+2; j++){
                    location[j][0] = sc.nextInt();
                    location[j][1] = sc.nextInt();
                }

                Queue<Integer> q = new LinkedList<>();
                boolean[] visited = new boolean[n+2];
                q.offer(0);
                visited[0]= true;
            
                while(!q.isEmpty()){
                    int cur = q.poll();
                    if(cur == n+1)
                        break;

                    for(int j = 1; j<n+2; j++){
                        if(!visited[j]){
                            int dist = Math.abs(location[j][0]-location[cur][0]) + Math.abs(location[j][1]-location[cur][1]);

                            if(dist <=1000){
                                visited[j]= true;
                                q.offer(j);     
                            }
                        }
                    }
                }
            System.out.println(visited[n + 1]?"happy":"sad");
        }        
    }
}