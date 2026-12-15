class Solution {
    int count(int n){
        if(n == 0) return 0;
        if(n % 2 == 1) return 1 + count(n >> 1);
        return count(n >> 1);
    }
    public int[] countBits(int n) {
        int[] arr = new int[n + 1];

        for(int i = 0; i < n + 1; i++){
            int temp = i;
            arr[i] = count(temp);
        }
        return arr;
    }
}