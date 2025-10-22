import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("10 likdagi raqam kiriting: ");
        int a = sc.nextInt();
        int step = 10;
        while (step != 0) {
            System.out.println("""
                    1. 2Likka o'tish
                    2. 4 likka o'tish
                    0. Exit
                    """);
            step = sc.nextInt();
            int res;
            if (step == 1) {
                res = change(a, 2);
                System.out.println("2 likda : " + res);
            }
            if (step == 2) {
                res = change(a, 4);
                System.out.println("4 likda : " + res);
            }
        }
    }

    public static int change(int num, int a) {
        int res = 0;
        int k = 1;
        while (num > 0 ) {
            res += (num % a) * k;
            num = num / 2;
            k *= 10;
        }
        return res;
    }


}