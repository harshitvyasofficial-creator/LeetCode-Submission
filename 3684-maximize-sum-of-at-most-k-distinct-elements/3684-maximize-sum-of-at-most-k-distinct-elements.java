class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        int arr[] = Arrays.stream(nums).distinct().toArray();

        Arrays.sort(arr);

        int size = Math.min(arr.length, k);
        int ans[] = new int[size];

        for(int i = 0; i < size; i++) {
            ans[i] = arr[arr.length - 1 - i];
        }

        return ans;
    }
}
