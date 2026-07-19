import java.util.*;

class Solution {
    public String reverseVowels(String s) {
        int forw = 0;
        int backw = s.length() - 1;

        // Initialize with original string so setCharAt() works
        StringBuilder sb = new StringBuilder(s);

        while (forw < backw) {
            char left = s.charAt(forw);
            char right = s.charAt(backw);

            if ((left == 'A' || left == 'a' ||
                 left == 'E' || left == 'e' ||
                 left == 'I' || left == 'i' ||
                 left == 'O' || left == 'o' ||
                 left == 'U' || left == 'u') &&

                (right == 'A' || right == 'a' ||
                 right == 'E' || right == 'e' ||
                 right == 'I' || right == 'i' ||
                 right == 'O' || right == 'o' ||
                 right == 'U' || right == 'u')) {

                sb.setCharAt(forw, right);
                sb.setCharAt(backw, left);

                forw++;
                backw--;

            } else if (left == 'A' || left == 'a' ||
                       left == 'E' || left == 'e' ||
                       left == 'I' || left == 'i' ||
                       left == 'O' || left == 'o' ||
                       left == 'U' || left == 'u') {

                sb.setCharAt(backw, right);
                backw--;

            } else {

                sb.setCharAt(forw, left);
                forw++;
            }
        }

        return sb.toString();
    }
}
