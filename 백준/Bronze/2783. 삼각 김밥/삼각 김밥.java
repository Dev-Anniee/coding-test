import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double minPricePerGram = x / y;

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            double xi = sc.nextDouble();
            double yi = sc.nextDouble();
            double pricePerGram = xi / yi;

            if (pricePerGram < minPricePerGram) {
                minPricePerGram = pricePerGram;
            }
        }

        System.out.printf("%.2f\n", minPricePerGram * 1000);
        sc.close();
    }
}