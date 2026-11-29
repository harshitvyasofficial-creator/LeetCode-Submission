class Solution {
    public int maxFrequencyElements(int[] nums) {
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

        Arrays.sort(arr);
        int max = arr[arr.length-1];
        int ans = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == max){
                ans++;
            }
        }

        return ans;

    }
}