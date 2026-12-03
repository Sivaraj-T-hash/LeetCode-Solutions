
class Solution {
    public String frequencySort(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        StringBuilder ans = new StringBuilder();

        // Step 2: Find maximum and print
        while(!map.isEmpty()){

            int max = 0;
            char maxChar = ' ';

            for(char ch : map.keySet()){
                if(map.get(ch) > max){
                    max = map.get(ch);
                    maxChar = ch;
                }
            }

            // Append character according to frequency
            for(int i = 0; i < max; i++){
                ans.append(maxChar);
            }

            // Remove processed character
            map.remove(maxChar);
        }

        return ans.toString();
    }
}
