class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> cnt = new HashSet<>();
        
        for(int i = 0; i < nums.length; i++) {
            int j = nums[i];
            if(cnt.contains(j)){
                return true;
            }
            cnt.add(j);
        }

        return false;
    }
}