class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        int c = 0;
        for(int i : map.keySet()){
            if(map.get(i) > 1){
                c+= map.get(i)-1;
            }
        }

        return c;
    }
}




// int i = 0;
//         int x = i+1;
//         int c = 0;
//         while(i < nums.length-1 && x < nums.length){
//             if(nums[i] == nums[x]){
//                 c++;
//                 i++;
//             }else{
//                 x++;
//             }
//             if(x == nums.length){
//                 i++;
//                 x = i+1;
//             }
//         }

//         return c;