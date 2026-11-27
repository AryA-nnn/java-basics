import java.util.Scanner;

public class NumberTools{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an whole number : ");
        int num = sc.nextInt();
        if (num % 2==0){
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
        for (int i = 1; i <= 10; i++){
            int mul = num * i;
            System.out.println("" + num + "X" + "" + i + "=" + mul );
        }
        if (num > 0){
            int sum = 0;
        int  count = 1;
        while ( count <= num ){
         sum += count;
         count++;
        }
        System.out.println("Total: " + sum);
    }
    else{
        System.out.println("The number is either zero or negative");
    }
    }
}