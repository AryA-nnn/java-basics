import java.util.Scanner;

public class ArrayStats {
    public static long sum(int[] arr) {
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static double average(int[] arr) {
        double avg = (double) sum(arr) / arr.length;
        return avg;
    }

    public static int max(int[] arr) {
        int maximum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (maximum < arr[i]) {
                maximum = arr[i];
            }
        }
        return maximum;
    }

    public static int min(int[] arr) {
        int minimum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (minimum > arr[i]) {
                minimum = arr[i];
            }
        }
        return minimum;
    }

    public static void printReversed(int[] arr) {
        for (int i = (arr.length - 1); i >= 0; i--) {
            System.out.print((arr[i] + " "));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[5];

        for (int i = 0; i < num.length; i++) {
            System.out.println("Enter number " + (i + 1) + " : ");
            num[i] = sc.nextInt();
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
        for (int x : num) {
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.println("Total: " + sum(num));
        System.out.println("Average: " + average(num));
        System.out.println("Maximum: " + max(num));
        System.out.println("Minimum: " + min(num));
        printReversed(num);
    }
}
