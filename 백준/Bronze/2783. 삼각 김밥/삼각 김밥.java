import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        double minPricePerGram = (double) x / y;

        int n = sc.nextInt();

        // 3. N개 편의점 비교
        for (int i = 0; i < n; i++) {
            int xi = sc.nextInt();
            int yi = sc.nextInt();

            double pricePerGram = (double) xi / yi;
            if (pricePerGram < minPricePerGram) {
                minPricePerGram = pricePerGram;
            }
        }

        System.out.printf("%.2f\n", minPricePerGram * 1000);
        sc.close();
    }
}