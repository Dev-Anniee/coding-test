import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int iter = sc.nextInt();

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> {
            int absA = Math.abs(a);
            int absB = Math.abs(b);
            if(absA==absB) return Integer.compare(a,b);
            return Integer.compare(absA,absB);
        });
        
        for(int i=0; i<iter; i++){
            int input = sc.nextInt();
            if(input == 0){
                if(pq.isEmpty())
                    System.out.println(0);
                else{
                    System.out.println(pq.poll());
                }
            }
            else 
                pq.offer(input);
        }
    }
}