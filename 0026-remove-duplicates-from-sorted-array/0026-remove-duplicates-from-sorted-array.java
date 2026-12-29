class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> a=new LinkedHashSet<>();
        for(int i=0;i<nums.length;i++){
            a.add(nums[i]);
        }
        int index=0;
        for(int t:a){
            nums[index]=t;
            index++;
        }
        return index;
    }
}