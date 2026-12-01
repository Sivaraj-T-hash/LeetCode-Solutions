class Solution {
    public boolean isAnagram(String s, String t) {
        int hash[]=new int[26];
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            char t1=s.charAt(i);
            char t2=t.charAt(i);
            hash[t1-'a']++;
            hash[t2-'a']--;
        }
        for(int i=0;i<s.length();i++){
            char t1=t.charAt(i);
            if(hash[t1-'a']!=0){
                return false;
            }
        }
        return true;
    }
}