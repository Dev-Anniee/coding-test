import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        // N 개의 트로피 중에서 왼쪽에서 보이는 개수, 오른 쪽에서 보이는 개수 출력하기
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] trophy = new int[n];
        for(int i=0; i<n; i++){
            trophy[i] = sc.nextInt();
        }
        
        int left = 0;
        int leftCount = 0;
        for(int num : trophy){
            if(left<num){
                left = num;
                leftCount++;
            }
        }
        System.out.println(leftCount);
        
        int right = 0;
        int rightCount = 0;
        for (int i = trophy.length - 1; i >= 0; i--) {
            if(right<trophy[i]){
                right = trophy[i];
                rightCount ++;
            }
        }
        System.out.println(rightCount);
    }
}