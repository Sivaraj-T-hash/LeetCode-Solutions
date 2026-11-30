class Solution {
    public String reversePrefix(String word, char ch) {
        int index=0;
        String b="";
        for(int i=0;i<word.length();i++){
            char t=word.charAt(i);
            if(t==ch){
                index=i;
                b+=t+"";
                break;
            }
            else{
                b+=t+"";
            }
        }
        if(index==0){
            return word;
        }
        StringBuilder a=new StringBuilder(b);
        a.reverse();        
        for(int i=index+1;i<word.length();i++){
            a.append(word.charAt(i)+"");
        }
        return a.toString();
    }
}