import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int family1 = sc.nextInt();
        int family2 = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        int relation = sc.nextInt();
        for(int i = 0; i < relation; i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            graph.get(x).add(y);
            graph.get(y).add(x);
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1); // -1은 아직 방문하지 않음을 의미

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(family1);
        dist[family1] = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == family2) break; 

            for (int next : graph.get(curr)) {
                if (dist[next] == -1) { 
                    dist[next] = dist[curr] + 1;
                    queue.offer(next);
                }
            }
        }

        System.out.println(dist[family2]);
    }
}