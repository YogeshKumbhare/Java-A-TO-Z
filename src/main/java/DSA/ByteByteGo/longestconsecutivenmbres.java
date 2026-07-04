package DSA.ByteByteGo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class longestconsecutivenmbres {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 6, 3, 33, 5, 6, 4, 8, 2, 10);

        System.out.println(longestChain(nums));
    }

    private static int longestChain(List<Integer> nums) {
        if (nums.isEmpty()) {
            return 0;
        }
        HashSet<Integer> set = new HashSet<>(nums);
        int longestchain = 0;
        for (Integer num : nums) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentchain = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum += 1;
                    currentchain += 1;
                }
                longestchain = Math.max(longestchain, currentchain);
            }
        }
        return longestchain;
    }
}
