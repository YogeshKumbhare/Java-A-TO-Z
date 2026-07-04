package DSA.ByteByteGo;

public class zigzagprogram {
    public static void main(String[] args) {
        String s = "PAYPALISHIRING";
        int numRows = 3;
        zigzagprogram zigzagprogram = new zigzagprogram();
        System.out.println(zigzagprogram.convert(s, numRows));
    }
    public String convert(String s, int numRows) {
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }
        StringBuilder builder = new StringBuilder();

        int cycleLen = 2 * numRows - 2;

        for (int i = 0; i < numRows; i++) {
            for (int j = i; j < s.length(); j += cycleLen) {
                builder.append(s.charAt(j));
                int diag = j + cycleLen - 2 * i;
                if (i != 0 && i != numRows - 1 && diag < s.length()) {
                    builder.append(s.charAt(diag));
                }
            }

        }
        return builder.toString();
    }

}



