class Solution {
    public boolean rotateString(String s, String goal) {
        char a[]=s.toCharArray();
        for(int i=0;i<a.length;i++){
            char t=a[0];
            for(int j=1;j<a.length;j++){
                a[j-1]=a[j];
            }
            a[a.length-1]=t;
            if((new String(a)).equals(goal)){
                return true;
            }
            System.out.print(new String(a)+" ");
        }
        return false;
    }
}