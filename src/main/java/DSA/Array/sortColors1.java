package DSA.Array;

import java.util.Arrays;

public class sortColors1 {

    public static void main(String[] args) {
        int arr[]={0,2,1,2,0,1,0,2,1};
        int res[]=  sortColors1(arr);
        System.out.println(Arrays.stream(res).boxed().toList());
    }

    private static int[] sortColors1(int[] arr) {
        int start = 0;
        int mid = 0;
        int end = arr.length - 1;

        while (mid <= end) {
            switch (arr[mid]){
                case 0:
                    swap1(arr, start , mid);
                    mid++;
                    start++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap1(arr, mid, end);
                    end --;
                    break;
            }
        }
       return arr;
    }

    private static void swap1(int[] arr, int start, int mid) {

        int temp = arr[start];
        arr[start] = arr[mid];
        arr[mid] = temp;

    }
}
