import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for(int i=0; i<N*N; i++){
            int input = sc.nextInt();
            pq.offer(input);
            if(pq.size() > N) pq.poll();
        }
        
        System.out.println(pq.peek());
    }
}