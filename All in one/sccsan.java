import java.util.Scanner;

public class sccsan {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in); // Create scanner object

        // System.out.println("Enter your name:");
        // String name = sc.nextLine();
        // System.out.println("Your name is:" + name);

        // System.out.println("Enter your age:");
        // int age = sc.nextInt();
        // System.out.println("Your name is:" + age);
        // System.out.println("Hello, " + name + " you are " + age);

        System.out.println("Enter your number:");
        int num = sc.nextInt();
        System.out.println("Factorial of:" + num + ":" + Factorial(num));
        
    }

    {
       
        int num = 5;   
        int fact = Factorial(num);   
        System.out.println("Factorial of " + num + " is: " + fact);
    
    }

    static int Factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++){
            result *= i;
        }
        return result;
    }






}
