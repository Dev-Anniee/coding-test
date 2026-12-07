import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int iter = sc.nextInt();

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<iter; i++){
            int input = sc.nextInt();
            if(input == 0){
                if(pq.isEmpty())
                    System.out.println(0);
                else{
                    System.out.println(pq.poll());
                    //pq.clear();
                }
            }
            else 
                pq.offer(input);
        }
    }
}