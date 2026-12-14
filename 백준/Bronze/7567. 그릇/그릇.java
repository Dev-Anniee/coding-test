import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        char pre = input.charAt(0);
        int result = 10;
        for(int i=1; i<input.length(); i++){
            char ch = input.charAt(i);
            if(pre != ch)
                result +=10;           
            else 
                result+=5;

            pre = input.charAt(i);
        }

        System.out.println(result);
    }
}