class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mp.containsValue(nums[i])){
                return true;
            }
            mp.put(i,nums[i]);
        }
        return false;
        
    }
}