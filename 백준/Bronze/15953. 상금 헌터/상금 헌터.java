import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(fs_2017(a)+fs_2018(b));
        }
    }

    public static int fs_2017(int num){
        if (num <= 0) return 0;
        if(num<=1)
            return 5000000;
        else if(num<=3)
            return 3000000;
        else if(num<=6)
            return 2000000;
        else if(num<=10)
            return 500000;
        else if(num<=15)
            return 300000;
        else if(num<=21)
            return  100000;
        else 
            return 0;
    }

    public static int fs_2018(int num){
        if (num <= 0) return 0;
        if(num<=1)
            return 5120000;
        else if(num<=3)
            return 2560000;
        else if(num<=7)
            return 1280000;
        else if(num<=15)
            return 640000;
        else if(num<=31)
            return 320000;
        else 
            return 0;
    }
}