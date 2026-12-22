import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0; i<t; i++){
            int n = sc.nextInt();   
            boolean[] isOpen = new boolean[n+1];
            Arrays.fill(isOpen, 1, n + 1, true);
            
            for(int j=2; j<=n; j++){
                for(int k=j; k<=n; k+=j){
                    isOpen[k] = !isOpen[k];
                }
            }
            int count =0;
            for(int j=0; j<n+1; j++){
                if(isOpen[j])
                    count ++;
            }
            System.out.println(count);
        }
    }
}