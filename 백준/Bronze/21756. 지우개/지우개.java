import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        int len = n;
        while (len > 1) {
            int idx = 0;
            for (int i = 1; i < len; i += 2) {
                arr[idx++] = arr[i];
            }
            len = idx;
        }

        System.out.println(arr[0]);
    }
}