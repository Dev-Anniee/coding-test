import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            int[] shop = new int[n];
            for(int j=0; j<n; j++){
                shop[j] = sc.nextInt();
            }
            Arrays.sort(shop);
            int answer = 2*(shop[n-1]-shop[0]);
            System.out.println(answer);
        }
    }
}