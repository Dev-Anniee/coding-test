import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String N = sc.next();
        int B = sc.nextInt();

        long result = 0;
        for (int i = 0; i < N.length(); i++) {
            char ch = N.charAt(i);
            int value;

            if ('0' <= ch && ch <= '9') {
                value = ch - '0';
            } else {
                value = ch - 'A' + 10;
            }

            result += value * (long) Math.pow(B, N.length() - i - 1);
        }

        System.out.println(result);
    }
}