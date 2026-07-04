package DSA.ByteByteGo;

import java.util.Arrays;
import java.util.List;

public class zeroshiftright {

    static void main() {
        List<Integer> list = Arrays.asList(0, 2, 0, 0, 5, 6, 7, 8, 9, 10);
        System.out.println("Before :" + Arrays.toString(list.toArray()));
            int left = 0;
        for(int right = 0; right < list.size(); right++){
           if(list.get(right) != 0){
               if(right != left){
                   int temp = list.get(left);
                   list.set(left, list.get(right));
                   list.set(right, temp);
               }
            left ++;
           }
        }
        System.out.println("Right :" +Arrays.toString(list.toArray()));
    }
}
