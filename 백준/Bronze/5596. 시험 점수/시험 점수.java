import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int minkuk_score = 0;
        for(int i=0; i<4; i++){
            minkuk_score += sc.nextInt();
        }

        int mansae_score = 0;
        for(int i=0; i<4; i++){
            mansae_score += sc.nextInt();
        }
        
        System.out.println(minkuk_score>=mansae_score?minkuk_score:mansae_score);
    }
}