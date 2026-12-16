class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length;i++){

            int RequiredNum = target-nums[i];

            if(map.containsKey(RequiredNum)){
                return new int[]{map.get(RequiredNum),i};
            }
            map.put(nums[i],i);
        }
           
        return new int[]{};
        
    }
}