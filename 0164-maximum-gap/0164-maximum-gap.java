class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);

        int max = 0;
        int x = 0;
        if(nums.length > 1){
           for(int i = 0; i < nums.length-1; i++){
                x =  nums[i+1] - nums[i];
                if(x > max){
                    max = x;
                }
            }
        }else{
            max = 0;
        }

        return max;
        

        
    }
}