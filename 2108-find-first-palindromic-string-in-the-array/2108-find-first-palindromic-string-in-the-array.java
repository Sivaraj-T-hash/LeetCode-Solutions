class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            String t=words[i];
            int l=0,r=t.length()-1;
            while(l<r){
                if(t.charAt(l)!=t.charAt(r)){
                    break;
                }
                l++;
                r--;
            }
            if(l>=r){
                return t;
            }
            
        }
        return "";
    }
}