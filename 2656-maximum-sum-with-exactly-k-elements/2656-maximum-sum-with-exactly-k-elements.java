class Solution {
    public int maximizeSum(int[] arr, int k) {
        int sum = 0;

        for(int i = 0; i < k; i++){
            int max = 0;
            int idx = 0;
            for(int j = 0; j < arr.length; j++){
                if(arr[j] > max){
                    max = arr[j];
                    idx = j;
                }
            }
            sum += max;
            arr[idx]++;
        }

        return sum;
    }
}