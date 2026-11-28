import java.util.Scanner;

public class NumberTools {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void printTable(int n) {
        for (int i = 1; i <= 10; i++) {
            int mul = n * i;
            System.out.println(n + " x " + i + " = " + mul);
        }
    }

    public static long sumUpToFormula(long n) {
        return n * (n + 1) / 2;
    }
    public static long sumUpTo(int n){
        long sum = 0;
        int num = 1;
        while ( num <= n) {
            sum += num;
            num++;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a whole number : ");
        int num = sc.nextInt();
        if (isEven(num)) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        if (num > 0) {
            System.out.println("Positive");
        } else if (num < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        printTable(num);
        if (num > 0) {
            System.out.println("Total: " + sumUpToFormula(num));
            System.out.println("Total: " + sumUpTo(num));
        } else {
            System.out.println("The number is either zero or negative");
        }
    }
}