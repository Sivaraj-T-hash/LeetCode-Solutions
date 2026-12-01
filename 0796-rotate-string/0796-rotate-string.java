class Solution {
    public boolean rotateString(String s, String goal) {
        String a="";
        if(s.length()!=goal.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            a=a+s;
            if(a.contains(goal)){
                return true;
            }
        }
        return false;
    }
}