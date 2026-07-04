package DSA.Array;

import java.util.Arrays;

public class sortColors {

    public static void main(String[] args) {
        int arr[]={0,2,1,2,0,1,0,2,1};
        int res[]=  sortColors1(arr);
        System.out.println(Arrays.stream(res).boxed().toList());
    }

    private static int[] sortColors1(int[] arr) {
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;
        int i = 0;

        while(i <= right){
            if(arr[i] == 0){
               int temp =  arr[left];
               arr[left] = arr[i];
               arr[i] = temp;
               left ++;
               i++;
            } else if( arr[i] == 2 ){
                int temp = arr[right];
                arr[right] = arr[i];
                arr[i] = temp;
                right --;
            }else{
                i++;
            }
        }
        return arr;
    }
}
