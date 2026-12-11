class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.equals("")){
            return true;
        }
        if(t.equals("")){
            return false;
        }
        char a[]=s.toCharArray();
        char b[]=t.toCharArray();
        int index=0;
        int count=0;
        for(char c:b){
            if(a[index]==c){
                count++;
                index++;
            }
            if(count==a.length){
            return true;
        }   
        }
        if(count==a.length){
            return true;
        }
        return false;
    }
}