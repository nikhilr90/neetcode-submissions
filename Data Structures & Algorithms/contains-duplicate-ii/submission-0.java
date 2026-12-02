class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int idx = 0 ; idx < nums.length ; idx++){
            if(map.containsKey(nums[idx]) && idx-map.get(nums[idx]) <= k)
                return true;
            map.put(nums[idx],idx);
        }
        return false;
    }
}