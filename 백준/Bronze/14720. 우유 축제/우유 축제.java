import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        //영학 딸기(0) -> 초코(1) -> 바나나(2) -> 딸기 (0)
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int expected = -1;
        int answer =0;
        
        for(int i=0; i<n; i++){
            int milk = sc.nextInt();
            if(milk - expected == 1){
                answer++;
                if(milk ==2)
                    expected = -1;
                else expected = milk;
            }
            else
                continue;
        }
        System.out.println(answer);
    }
}