package recurssion;

public class ClimbingStairs {
    public static void main(String[] args) {

        System.out.println(recurssiveClimbStairs(6));
        System.out.println(climbStairsTabulation(6));

    }


    public static int recurssiveClimbStairs(int n) {
        if (n <= 2)
            return n;

        return recurssiveClimbStairs(n - 1) + recurssiveClimbStairs(n - 2);
    }

     public static int climbStairsTabulation(int n){
        int[] arr = new int[n+1];
        arr[0] = 1;
        arr[1] = 1;
        for (int i = 2; i < arr.length; i++) {
            arr[i] = arr[i-1] + arr[i-2];
        }
        return arr[arr.length-1];
     }
}
