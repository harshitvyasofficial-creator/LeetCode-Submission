class Solution {
    public int[] numberGame(int[] arr) {
        Arrays.sort(arr);
        for(int i = 0; i < arr.length; i+=2){
           int t = arr[i];
           arr[i] = arr[i+1];
           arr[i+1] = t;
        }

        return arr;
    }
}