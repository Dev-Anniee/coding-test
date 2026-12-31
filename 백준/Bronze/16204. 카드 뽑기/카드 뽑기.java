import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        // N 개의 카드 중 앞면 M개 O N-M개 X , 뒷면 K개 O, N-K개 X 
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(Math.min(m,k)+Math.min(n-m, n-k));
    }
}