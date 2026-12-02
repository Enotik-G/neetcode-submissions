class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ars = new int[nums.length * 2]; 
        int j = 0;
        for(int i = 0; i < ars.length ; i++) {
            if(j == nums.length) {
                j = 0;
            }
            ars[i] = nums[j];
            j = j + 1;
        }

        return ars;
    }
}