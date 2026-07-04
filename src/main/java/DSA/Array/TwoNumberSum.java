package DSA.Array;

import java.util.List;

public class TwoNumberSum {
    public static void main(String[] args) {
        int[] arr = {1, 3,5,7,9};

        boolean subsequences = findTwoNumberSumElements(arr, 6);

        System.out.println("Found of two pair with target : " + subsequences);
    }

    private static boolean findTwoNumberSumElements(int[] arr, int target) {
        int right = arr.length - 1;
        int left = 0;
        while (left < right) {
            if (arr[left] + arr[right] == target) {
                return true;
            }
            if (arr[left] + arr[right] < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

}

