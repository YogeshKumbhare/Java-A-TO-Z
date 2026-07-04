package DSA.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ArrayBurstProblem {
    public static void main(String[] args) {
        List<String> current1 = Arrays.asList("a", "b", "b","b","c", "e", "f", "e", "h");

        int busrArray = 3;

        List<String> current = getStrings(current1, busrArray);

        System.out.println("Final Array after bursting: " + current);
    }

    private static List<String> getStrings(List<String> current1, int busrArray) {
        List<String>  current = new ArrayList<>(current1);

        boolean flag = true;

        while (flag) {
            flag = false;

            List<String> next = new ArrayList<>();

            for (int i = 0; i < current.size(); ) {

                int j = i;
                while (j < current.size() && current.get(j).equals(current.get(i))) {
                    j++;
                }


                int count = j - i;

                if (count >= busrArray) {
                    flag = true;

                } else {
                    for (int k = i; k < j; k++) {
                        next.add(current.get(k));
                    }
                }
                i = j;

            }
            current = next;
        }
        return current;
    }

}
