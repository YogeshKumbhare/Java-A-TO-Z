package DSA.ByteByteGo;
import java.util.*;

public class TripletSum {
    static void main() {
        ArrayList<Integer> n  =  new ArrayList<>();
        n.add(1);
        n.add(2);
        n.add(3);
        n.add(4);

        int target = 6;

        for (int i = 0;i<n.size();i++) {
            for(int j=i+1;j<n.size();j++){
                for(int k=j+1;k<n.size();k++){

                    if(n.get(i) +n.get(j) +n.get(k) == target){
                        ArrayList<Integer> temp = new ArrayList<>();
                        temp.add(n.get(i));
                        temp.add(n.get(j));
                        temp.add(n.get(k));
                        Collections.sort(temp);
                        System.out.println(Arrays.toString(temp.toArray()));
                    }
                }
            }
        }
    }
}
