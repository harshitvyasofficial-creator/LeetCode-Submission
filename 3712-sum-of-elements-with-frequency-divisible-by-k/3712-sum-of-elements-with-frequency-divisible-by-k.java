class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        int[] arr = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            int c = 0;
            for(int j = 0; j < nums.length; j++){
                if(nums[i] == nums[j]){
                    c++;
                }
            }
            arr[i] = c;
        }

        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]%k == 0){
                sum += nums[i];
            }
        }

        return sum;
    }
}