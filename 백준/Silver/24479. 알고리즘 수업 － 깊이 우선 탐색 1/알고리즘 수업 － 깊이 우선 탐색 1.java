import java.util.*;

// The main method must be in a class named "Main".
class Main {
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static int[] visited;
    static int count = 1;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int r = sc.nextInt();
        
        visited = new int[n + 1];
        for(int i=0; i<=n; i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();  

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for(int i=1; i<=n; i++){
            Collections.sort(graph.get(i));
        }

        dfs(r);
        
        for(int i=1; i<=n; i++){
            System.out.println(visited[i]);
        }  
    }
    
    static void dfs(int start){
        visited[start] = count++;
        for(int next : graph.get(start)){
            if(visited[next]==0)
                dfs(next);
        }
    }
}