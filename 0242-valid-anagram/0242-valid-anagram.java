class Solution {
    public boolean isAnagram(String s, String t) {
        int hash1[]=new int[26];
        int hash2[]=new int[26];
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            char t1=s.charAt(i);
            char t2=t.charAt(i);
            hash1[t1-'a']++;
            hash2[t2-'a']++;
        }
        for(int i=0;i<s.length();i++){
            char t1=t.charAt(i);
            if(hash1[t1-'a']!=hash2[t1-'a']){
                return false;
            }
        }
        return true;
    }
}