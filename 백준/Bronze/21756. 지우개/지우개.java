import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        while (arr.length > 1) {
            int[] next = new int[arr.length / 2];
            int idx = 0;
            for (int i = 1; i < arr.length; i += 2) {
                next[idx++] = arr[i];
            }
            arr = next;
        }

        System.out.println(arr[0]);
    }
}