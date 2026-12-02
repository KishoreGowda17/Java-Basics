package recurssion;

public class FibonacciPureRecursion {
    
    public static void main(String[] args) {
        
        int size = 3;
        long result = fibRecursive(size);
        System.out.println("Result = " + result);
    }

    public static long fibRecursive(int n) {
    if (n <= 1) {
        return n;
    }
    long previous = fibRecursive(n - 1);
    long beforePrevious = fibRecursive(n - 2);
    long result = previous + beforePrevious;
    return result;
}
}
