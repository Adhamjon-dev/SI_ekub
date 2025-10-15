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
                    0. Exit
                    """);
            step = sc.nextInt();
            if (step == 1) {
                int res = 0;
                int k = 1;
                while (a > 0 ) {
                    res += (a % 2) * k;
                    a = a / 2;
                    k *= 10;
                }
                System.out.println("2 likda : " + res);
            }
        }
    }
}