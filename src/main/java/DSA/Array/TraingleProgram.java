package DSA.Array;

import java.util.Arrays;

public class TraingleProgram {

    public static void main(String[] args) {
        int[] arr = {11,4,9,6,15,18};

        int subsequences = findTraingleEquationMethod(arr);

        System.out.println("Found of two pair with target : " + subsequences);
    }

    private static int findTraingleEquationMethod(int[] arr) {
        Arrays.sort(arr);

        int count = 0;

        //fix the largest side as arr[i]

        for (int i = arr.length - 1; i >= 2; i--) {

            int left = 0;
            int right = i - 1;

            while (left < right) {
                if (arr[left] + arr[right] > arr[i]) {
                    System.out.println(arr[left] + " " + arr[right] + " " + arr[i]);
                    count += right - left;
                    right--;
                } else {
                    left++;
                }
            }
        }
        return count;
    }
}

