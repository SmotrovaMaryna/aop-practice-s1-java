package homework.h11;

class Solution {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");
        while (word.length() < k) {
            int currentLength = word.length();
            for (int i = 0; i < currentLength; i++) {
                char ch = word.charAt(i);
                char shifted;
                if (ch == 'z') {
                    shifted = 'a';
                } else {
                    shifted = (char) (ch + 1);
                }
                word.append(shifted);
            }
        }
        return word.charAt(k - 1);
    }
}
