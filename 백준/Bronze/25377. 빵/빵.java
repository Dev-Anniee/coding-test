import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        // 가게의 수 n, 가게까지 가는 데 시간 A, 현재 시점에서 빵이 들어올 때까지 시간 B
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int answer = 1001;
        for(int i =0; i<n; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            if(a<=b){
                if(answer>b)
                    answer = b;
            }
        }
        System.out.println(answer==1001?-1:answer);
    }
}