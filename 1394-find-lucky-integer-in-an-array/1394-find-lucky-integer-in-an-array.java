class Solution {
    public int findLucky(int[] arr) {
        int sum = -1;
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            int c = 0;
            for(int j = 0; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    c++;
                }
            }
           if(c == arr[i] && c > max){
                sum = arr[i];
                max = arr[i];
            }
        }

        return sum;
    }
}