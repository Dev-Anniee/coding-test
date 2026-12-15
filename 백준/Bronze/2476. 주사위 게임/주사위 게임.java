import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int maxScore = 0;
        int curScore = 0;
        
        for(int i=0; i<N; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if(a==b&&b==c)
                curScore = 10000+a*1000;
            else if(a==b || a==c)
                curScore = 1000 + a*100;
            else if(b==c)
                curScore = 1000 + b*100;
            else 
                curScore = Math.max(Math.max(a, b), c) * 100;

            maxScore = Math.max(maxScore,curScore);
        }

        System.out.println(maxScore);
    }
}