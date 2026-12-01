class Solution {
    public int smallestEvenMultiple(int n) {
        boolean a=true;
        int t=n;
        int ans=0;
        while(a){
            if(t%2==0 && t%n==0){
                a=false;
                ans=t;
            }
            t++;
        }
        return ans;
    }
}