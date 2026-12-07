import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 0; t < T; t++) {
            int size = sc.nextInt();
            System.out.println((size + 1) / 2);

            ArrayList<Integer> list = new ArrayList<>();
            int printCount = 0;

            for (int i = 0; i < size; i++) {
                list.add(sc.nextInt());

                if (i % 2 == 0) {
                    Collections.sort(list);
                    System.out.print(list.get(i / 2) + " ");
                    printCount++;

                    if (printCount % 10 == 0) {
                        System.out.println();
                    }
                }
            }

            if (printCount % 10 != 0) {
                System.out.println();
            }
        }
    }
}