package DSA.Array;

import java.util.*;

public class ArrayThreeElementSumZero {
    // time complexity O(n3)
//    public static List<List<Integer>> findSubsequencesEndingWithZero(int[] arr) {
//        List<List<Integer>> list = new ArrayList<>();
//        int n = arr.length;
//
//        for (int i = 0; i < n - 2; i++) {
//            for (int j = i + 1; j < n - 1; j++) {
//                for (int k = j + 1; k < n; k++) {
//                    if (0 == arr[i] + arr[j] + arr[k]) {
//                        List<Integer> tmepList = new ArrayList<>();
//                        tmepList.add(arr[i]);
//                        tmepList.add(arr[j]);
//                        tmepList.add(arr[k]);
//                        list.add(tmepList);
//                    }
//                }
//            }
//        }
//        return list;
//    }



    public static void main(String[] args) {
        int[] arr = {1, 5, -1, 1, -5, 0};

        List<List<Integer>> subsequences = findSubsequencesEndingWithZero(arr);
        for (List<Integer> triplet : subsequences)
            System.out.println(triplet.get(0) + " " + triplet.get(1)
                    + " " + triplet.get(2));
        System.out.println("All subsequences found: " + subsequences);
    }

    //On2 time complexity
    private static List<List<Integer>> findSubsequencesEndingWithZero(int[] arr) {

        List<List<Integer>> result = new ArrayList<>();

        int n = arr.length;

        for (int i=0; i< n - 2; i++) {

            Set<Integer> set = new HashSet<>();

            for (int j=i+1; j<n; j++) {
                int complete = -(arr[i] + arr[j]);

                if(set.contains(complete)){
                    result.add(Arrays.asList(arr[i], arr[j], complete));
                }
                set.add(arr[j]);
            }

        }
        return result;

    }
}
