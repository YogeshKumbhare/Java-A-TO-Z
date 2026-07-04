package DSA.Array;

import java.util.Arrays;

public class moveAllZeroEnd {
    //O(n)
    public static int[] moveAll(int num[]){

        int nextNonZero = 0;
        for(int i=0;i<num.length;i++){
            if(num[i] != 0){
                int temp=num[nextNonZero];
                num[nextNonZero]=num[i];
                num[i]=temp;
                nextNonZero++;
            }
        }
        return num;
    }
    public static void main(String[] args) {
        int arr[]={0,2,3,2,0,0,4,5,1};
        int res[]=moveAll(arr);
        System.out.println(Arrays.stream(res).boxed().toList());
        }
}
