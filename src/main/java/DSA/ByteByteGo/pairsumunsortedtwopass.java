package DSA.ByteByteGo;

import java.util.ArrayList;
import java.util.HashMap;


public class pairsumunsortedtwopass {
    static void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-1);
        list.add(3);
        list.add(4);
        list.add(2);
        ArrayList<Integer> result = pair_sum_unsorted(list, 3);
        System.out.println(result.toString());
    }


    public static ArrayList<Integer> pair_sum_unsorted(ArrayList<Integer> nums, int target) {
        // First pass: Populate the hash map with each number and its index.
        HashMap<Integer, Integer> numMap = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            numMap.put(nums.get(i), i);
        }
        ArrayList<Integer> result = new ArrayList<>();

        // Second pass: Check for each number's complement in the hash map.
        for (int i = 0; i < nums.size(); i++) {
            int complement = target - nums.get(i);
            if (numMap.containsKey(complement) && numMap.get(complement) != i) {
                result.add(i);
                result.add(numMap.get(complement));
                return result;
            }
        }
        return null;
    }
}


