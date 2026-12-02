package recurssion;

public class FibonacciLoop {
    public static void main(String[] args) {
        
        System.out.println(fibonacci(6));
    }
    
    public static int fibonacci(int n){
        int[] arr = new int[n+1];

        arr[0] = 0;
        arr[1] = 1;

        for (int i = 2; i < arr.length; i++) {
            arr[i] = arr[i - 1] + arr[i - 2];
        }
        
        return arr[arr.length - 1];
    }
}
