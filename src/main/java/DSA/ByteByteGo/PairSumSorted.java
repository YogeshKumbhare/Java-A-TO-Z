package DSA.ByteByteGo;

import java.util.ArrayList;

class PairSumSorted {
    static void main(String[] args) {
        int nums[] = new int[]{-5, -2, 3, 4, 6};
        int target = 7;
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
          for(int j = i + 1; j < nums.length; j++) {

              if(nums[i] + nums[j] == target){
                  list.add(nums[i]);
                  list.add(nums[j]);
                  System.out.println(list);
              }

          }
        }

    }
}
