package DSA.ByteByteGo;

public class IsPalindromeValid {
    static void main() {

        String str = "12454512";
        boolean result = isPalindromeValid(str);

        System.out.println(result);
    }

    private static boolean isPalindromeValid(String str) {
         int left = 0;
         int right = str.length() - 1;

    while(left < right ){
        while( left < right && !Character.isLetter(str.charAt(left)) ){
            left++;
        }

        while(left < right && !Character.isLetter(str.charAt(right)) ){
            right--;
        }

        if(Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))){

            return false ; //System.out.println("Not palindrome");

        }
        left++;
        right--;

     }
        return true;
    }
}
