import java.util.Scanner;

public class kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int square = n * n;

        int digits = String.valueOf(n).length();
        int divisor = (int) Math.pow(10, digits);

        int left = square / divisor;
        int right = square % divisor;

        if (left + right == n)
            System.out.println("Kaprekar number");
        else
            System.out.println("Not a kaprekar number");

    }
}