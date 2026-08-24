import java.util.*;

class Solution {
    public String removeDuplicateLetters(String s) {
        String y = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (y.contains(String.valueOf(ch))) {
                continue;
            }

            while (y.length() > 0 &&
                   y.charAt(y.length() - 1) > ch &&
                   s.substring(i + 1).contains(String.valueOf(y.charAt(y.length() - 1)))) {

                y = y.substring(0, y.length() - 1);
            }

            y += ch;
        }

        return y;
    }
}