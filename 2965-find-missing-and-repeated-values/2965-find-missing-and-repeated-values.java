class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        HashMap<Integer, Integer> map = new HashMap();
        for(int i = 1; i <= grid.length * grid.length; i++){
            map.put(i,0);
        }

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid.length; j++){
                map.put(grid[i][j], map.getOrDefault(grid[i][j], 0)+1);
            }
        }

        int arr[] = new int[2];
        for(int i : map.keySet()){
            if(map.get(i) == 2){
                arr[0] = i; 
            }

            if(map.get(i) == 0){
                arr[1] = i;
            }
        }

        return arr;
        
        
    }
}