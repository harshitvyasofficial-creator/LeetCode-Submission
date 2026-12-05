class Solution {
    public int findNumbers(int[] nums) {
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            int c = 0;
            while(nums[i] > 0){
                int x = nums[i]%10;
                c++;
                nums[i] /= 10;
            }

            if(c%2 == 0){
                ans++;
            }
        }

        return ans;
    }
}