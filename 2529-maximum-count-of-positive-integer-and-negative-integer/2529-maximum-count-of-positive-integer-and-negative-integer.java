class Solution {
    public int maximumCount(int[] nums) {
        int cp = 0;
        int cn = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > 0){
                cp++;
            }else if(nums[i] < 0){
                cn++;
            }
        }

        if(cn >= cp){
            return cn;
        }else{
            return cp;
        }
    }
}