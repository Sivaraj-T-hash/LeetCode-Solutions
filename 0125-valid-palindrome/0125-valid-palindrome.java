class Solution {
    public boolean isPalindrome(String s) {
        int l=0,r=s.length()-1;
        while(l<r){
            char le=s.charAt(l);
            char ri=s.charAt(r);
            if(!Character.isLetterOrDigit(le)){
                l++;
            }
            else if(!Character.isLetterOrDigit(ri)){
                r--;
            }
            else{
                if(Character.toLowerCase(le)!=Character.toLowerCase(ri)){
                    return false;
                }
                l++;
                r--;
            }
        }
        return true;
    }
}