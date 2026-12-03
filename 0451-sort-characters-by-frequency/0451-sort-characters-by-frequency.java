class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        char s1[]=s.toCharArray();
        for(char ch:s1){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        StringBuilder ans=new StringBuilder();
        while(!map.isEmpty()){
        int max=0;
        char maxchar=' ';
        for(char ch:map.keySet()){
            int t=map.get(ch);
            if(t>max){
                max=t;
                maxchar=ch;
            }
        }
        for(int i=0;i<max;i++){
            ans.append(maxchar);
        }
        map.remove(maxchar);
        }
        return ans.toString();
    }
}