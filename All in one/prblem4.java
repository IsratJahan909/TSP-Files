public class prblem4 {
    public static void main(String[] args) {
       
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
