class Solution {
    public int missingNumber(int[] nums) {
        Set<Integer> a=new LinkedHashSet<>();
        for(int i=0;i<nums.length;i++){
            a.add(nums[i]);
        }
        for(int i=0;i<=nums.length;i++){
            if(!a.contains(i)){
                return i;
            }
        }
        return 0;
    }
}