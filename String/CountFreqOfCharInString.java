import java.util.*;
class CountFreqOfCharInString {
    public static void main(String[] args) {

        String str = "programming";

        for (int i = 0; i < str.length(); i++) {

            boolean visited = false;

            // Check if character already counted
            for (int j = 0; j < i; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    visited = true;
                    break;
                }
            }

            if (visited) {
                continue;
            }

            int count = 0;

            // Count frequency
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            System.out.println(str.charAt(i) + " = " + count);
        }
    }
}
