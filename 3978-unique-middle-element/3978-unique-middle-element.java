class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int c = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == nums[nums.length/2]){
                c++;
            }
            if(c > 1){
                return false;
            }
        }

        return true;
    }
}