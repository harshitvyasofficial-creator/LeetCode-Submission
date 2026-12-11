class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int arr[] = new int[nums1.length];

        for(int i = 0; i < nums1.length; i++){
            int idx = Integer.MAX_VALUE;
            int ans = -1;
            for(int j = 0; j < nums2.length; j++){
                if(nums1[i] == nums2[j]) idx = j;
                if(j > idx && nums2[j] > nums1[i]){
                    ans = nums2[j];
                    break;
                }             
            }
            arr[i] = ans;
        }
        return arr;
    }
}