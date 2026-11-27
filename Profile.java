import java.util.Scanner;

public class Profile{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String name = sc.nextLine();
        System.out.println("Enter your age : ");
        int age = sc.nextInt();
        System.out.println("Enter your CGPA : ");
        double CGPA = sc.nextDouble();
        System.out.println("" + name + " is " + age + " years old with a CGPA of " + CGPA);
        

    }
}