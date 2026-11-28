import java.util.Scanner;

public class NumberTools{
    public static boolean isEven(int n){
        return n % 2 == 0;
    }
    public static void printTable(int n){
            for (int i = 1; i <= 10; i++){
                int mul = n * i;
                System.out.println(n + " X " + i + " = " + mul );
        }
    }
    public static int sumUpToFormula(int n){
        return n * (n + 1) / 2;
    }
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a whole number : ");
        int num = sc.nextInt();
        if (isEven(num)){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
        if (num > 0) {
            System.out.println("Positive");
        }
        else if (num < 0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }
        printTable(num);
        if (num > 0){
            System.out.println("Total: " + sumUpToFormula(num));
        }
        else{
            System.out.println("The number is either zero or negative");
        }
    }
}