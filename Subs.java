import java.util.Scanner;

public class Subs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println(".(Enter First Number)");
        int num1 = scanner.nextInt();

        System.out.println("Enter Second Number");
        int num2 = scanner.nextInt();

        int sub = num1 - num2;

        System.out.println(+sub);

        scanner.close();

    }
}