import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        
        int result = 0;
        int len = 1;
        long start = 1;
        
        while(true){
            long nextStart = start*10;
            if(nextStart <= N){
                result += (9*start)*len;
                start = nextStart;
                len++;
            }
            else{
                result += (N-start+1)*len;
                break;
            }
        }
        System.out.println(result);
    }
}