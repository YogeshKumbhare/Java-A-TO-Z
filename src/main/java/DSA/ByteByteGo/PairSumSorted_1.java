package DSA.ByteByteGo;

import java.util.ArrayList;
import java.util.Arrays;

class PairSumSorted_1 {
    static void main(String[] args) {
        int nums[] = new int[]{-5, -2, 3, 4, 6};
        int target = 7;
        ArrayList<Integer> result = extracted(nums, target);
        System.out.println(Arrays.toString(result.toArray()));
}

    private static ArrayList<Integer> extracted(int nums[] , int target) {
        ArrayList<Integer> list = new ArrayList<>();
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];
            if(sum < target) {
                left ++;
            } else if (sum > target) {
                right --;
            } else {
                list.add(nums[left]);
                list.add(nums[right]);
                return list;
            }

        }
        return new ArrayList<>();

    }
}
