package recurssion;

import java.util.Scanner;

public class RecurssionPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for n : ");
        int n = sc.nextInt();

        printOneToN(1, n);
    }

    public static void printOneToN(int start, int n) {

        if (start > n) {
            return;
        }

        System.out.println(start);

        printOneToN(start + 1, n);
    }

}
