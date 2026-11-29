
class Solution {
    public String freqAlphabets(String s) {

        String a = "";

        for (int i = 0; i < s.length(); i++) {

            if (i + 2 < s.length() && s.charAt(i + 2) == '#') {

                int b = Integer.parseInt(s.substring(i, i + 2));

                a = a + (char)('a' + b - 1);

                i = i + 2;
            }
            else {

                int b = s.charAt(i) - '0';

                a = a + (char)('a' + b - 1);
            }
        }

        return a;
    }
}
