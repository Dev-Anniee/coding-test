import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        int[] alpha = new int[26];

        for(int i=0; i<input.length(); i++){
            int location = input.charAt(i)- 'a';
            alpha[location]++; 
        }

        for(int i : alpha)
            System.out.print(i+" ");
    }
}