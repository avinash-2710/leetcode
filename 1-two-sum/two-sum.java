class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>freq=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int comp=target-nums[i];
            if(freq.containsKey(comp)){
                return new int[] {freq.get(comp),i};
            }
            freq.put(nums[i],i);
        }
        return new int[] {-1,-1};
            }
}
