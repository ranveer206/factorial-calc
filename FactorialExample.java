public class FactorialExample {
    public static void main(String[] args) {
        int number = 5;
        long result = factorial(number);
        System.out.println("The factorial of " + number + " is: " + result);
    }

    public static long factorial(int n) {
        // Base case: factorial of 0 or 1 is 1
        if (n <= 1) {
            return 1;
        }
        // Recursive step: n! = n * (n-1)!
        return n * factorial(n - 1);
    }
}