class Solution {
    public String largestOddNumber(String num) {
        String ans="";
        
        int l=num.length();
            boolean a=true;
            while(l>0){
                String t1=num.substring(0,l);
                
                if((t1.charAt(t1.length()-1)-'0')%2!=0){
                    
                    ans=t1;
                    break;
                }
                else{
                    l--;
                }
            }
    
        return ans;
    }
}