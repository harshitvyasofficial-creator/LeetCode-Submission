class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int l = 0;
        int r = arr.length -1;

        while(l <= r){
            int m = (l+r)/2;
            if(m != 0 && m != arr.length-1 && arr[m] > arr[m+1] && arr[m-1] < arr[m]){
                return m;
            }else if(arr[m] < arr[m+1]){
                l = m + 1;
            }else{
                r = m - 1;
            }
        }

        return -1;
    }
}