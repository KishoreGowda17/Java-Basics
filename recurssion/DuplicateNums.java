package recurssion;

import java.util.Arrays;

public class DuplicateNums {

    public static void main(String[] args) {
        int arr[] = { 1, 0, 1, 4, 5, 3, 4, 2, 1 };

        duplicates(arr);
    }

    public static void duplicates(int arr[]) {
        Arrays.sort(arr);
        int max = arr[arr.length - 1];
        int freq[] = new int[max+1];

        for (int i = 0; i < arr.length; i++) {
            int count = arr[i];
            freq[count]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 1) {
                System.out.println(i);
            }
        }
    }
}
