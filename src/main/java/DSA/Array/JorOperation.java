package DSA.Array;

import java.util.Arrays;

public class JorOperation {
    public static void main(String[] args) {
        String S = "101101";
        String T = "011001";

        // Step 1: Count 0s and 1s available in T
        int count0 = 0;
        int count1 = 0;
        for (char c : T.toCharArray()) {
            if (c == '0') count0++;
            else if (c == '1') count1++;
        }

        // Step 2: Greedily build the best T from left to right
        StringBuilder bestT = new StringBuilder();
        StringBuilder xorResult = new StringBuilder();

        for (int i = 0; i < S.length(); i++) {
            char sChar = S.charAt(i);

            if (sChar == '1') {
                // To get a 1 in XOR, we prefer to place a 0 from T
                if (count0 > 0) {
                    bestT.append('0');
                    xorResult.append('1');
                    count0--;
                } else {
                    bestT.append('1');
                    xorResult.append('0');
                    count1--;
                }
            } else { // sChar == '0'
                // To get a 1 in XOR, we prefer to place a 1 from T
                if (count1 > 0) {
                    bestT.append('1');
                    xorResult.append('1');
                    count1--;
                } else {
                    bestT.append('0');
                    xorResult.append('0');
                    count0--;
                }
            }
        }

        // Output results
        System.out.println("Original S:   " + S);
        System.out.println("Rearranged T: " + bestT);
        System.out.println("Highest XOR:  " + xorResult);
    }
}

