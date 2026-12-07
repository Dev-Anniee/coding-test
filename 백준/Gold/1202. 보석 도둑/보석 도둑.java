import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int[][] info = new int[N][2];
        for (int i = 0; i < N; i++) {
            info[i][0] = sc.nextInt(); // 무게
            info[i][1] = sc.nextInt(); // 가격
        }

        int[] bags = new int[K];
        for (int i = 0; i < K; i++) {
            bags[i] = sc.nextInt();
        }

        // 1. 보석은 무게 오름차순, 가방은 허용 무게 오름차순 정렬
        Arrays.sort(info, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(bags);

        // 2. 가격 기준 최대 힙
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        long price = 0; // 최대 3,000억이므로 long 필수
        int idx = 0;    // 확인한 보석 위치 (다시 처음부터 안 봄)

        // 3. 작은 가방부터 하나씩 채우기
        for (int i = 0; i < K; i++) {
            // 현재 가방에 들어갈 수 있는 보석의 가격을 전부 힙에 넣음
            while (idx < N && info[idx][0] <= bags[i]) {
                pq.offer(info[idx][1]);
                idx++;
            }

            // 들어갈 수 있는 보석 중 가장 비싼 것 하나만 선택
            if (!pq.isEmpty()) {
                price += pq.poll();
            }
        }

        System.out.println(price);
    }
}