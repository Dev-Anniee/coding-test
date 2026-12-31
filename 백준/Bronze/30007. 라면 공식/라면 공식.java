import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        // 필요한 물의 양 = 라면 계수 a * (라면 수 x - 1) + 기본 물의 양 b 
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();

            int w = a *(x-1)+b;
            System.out.println(w);
        }
    }
}