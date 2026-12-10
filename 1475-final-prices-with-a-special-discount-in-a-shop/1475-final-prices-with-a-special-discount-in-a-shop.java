class Solution {
    public int[] finalPrices(int[] arr) {
        for(int i = 0; i < arr.length-1; i++){
            int x = 0;
            for(int j = i+1; j < arr.length; j++){
                if(arr[j] <= arr[i]){
                    x = arr[j];
                    break;
                }
            }
            arr[i] -= x;
        }

        return arr;
    }
}