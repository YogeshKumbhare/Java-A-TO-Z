package DSA.ByteByteGo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class VerifySuduko {
    static void main() {
        List<List<Integer>> board = Arrays.asList(
                Arrays.asList(5,3,4,6,7,8,9,1,2),
                Arrays.asList(6,7,2,1,9,5,3,4,8),
                Arrays.asList(1,9,8,3,4,2,5,6,7),
                Arrays.asList(8,5,9,7,6,1,4,2,3),
                Arrays.asList(4,2,6,8,5,3,7,9,1),
                Arrays.asList(7,1,3,9,2,4,8,5,6),
                Arrays.asList(9,6,1,5,3,7,2,8,4),
                Arrays.asList(2,8,7,4,1,9,6,3,5),
                Arrays.asList(3,4,5,2,8,6,1,7,9)
        );
        boolean flag = isVerifySuduko(board);
        System.out.println(flag);
    }

    private static boolean isVerifySuduko(List<List<Integer>> board) {
        List<HashSet<Integer>> rowset = new ArrayList<>();
        List<HashSet<Integer>> columnSet = new ArrayList<>();
        HashSet<Integer>[][] subsideOrders = new HashSet[3][3];
        for (int i = 0; i <9; i++) {
            rowset.add(new HashSet<>());
            columnSet.add(new HashSet<>());
        }
        for (int i = 0; i < 3 ; i++) {
            for (int j = 0; j < 3; j++) {
                subsideOrders[i][j] = new HashSet<>();
            }
        }
        for (int r=0;r<9;r++) {
            for(int  c=0;c<9;c++) {
                int num = board.get(r).get(c);
                 if(num == 0){
                     continue;
                 }
                 if(rowset.get(r).contains(num)){
                     return false;
                 }

                 if(columnSet.get(c).contains(num)){
                     return false;
                 }

                 if(subsideOrders[r/3][c/3].contains(num)){
                     return false;
                 }

                 rowset.get(r).add(num);
                 columnSet.get(c).add(num);
                 subsideOrders[r/3][c/3].add(num);

            }
        }

        return true;

    }
}
