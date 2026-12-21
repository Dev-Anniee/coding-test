import java.util.*;

class Main {
    static final int[] LIMIT_2017 = {1, 3, 6, 10, 15, 21};
    static final int[] PRIZE_2017 = {5_000_000, 3_000_000, 2_000_000, 500_000, 300_000, 100_000};

    static final int[] LIMIT_2018 = {1, 3, 7, 15, 31};
    static final int[] PRIZE_2018 = {5_120_000, 2_560_000, 1_280_000, 640_000, 320_000};

    static int getPrize(int rank, int[] limits, int[] prizes) {
        if (rank <= 0) return 0; // 불참 처리
        for (int i = 0; i < limits.length; i++) {
            if (rank <= limits[i]) return prizes[i];
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int total = getPrize(a, LIMIT_2017, PRIZE_2017)
                      + getPrize(b, LIMIT_2018, PRIZE_2018);
            System.out.println(total);
        }
    }
}