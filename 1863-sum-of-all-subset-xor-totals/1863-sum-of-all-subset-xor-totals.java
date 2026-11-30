class Solution {
    public int subsetXORSum(int[] nums) {
        ArrayList<ArrayList<Integer>> arr = subsetIteration(nums);
        int sum = 0;
        for(int i = 0; i < arr.size(); i++){
            int x = 0;
            for(int j = 0; j < arr.get(i).size(); j++){
                x ^= arr.get(i).get(j);
            }  
            sum += x;
        }

        return sum;
    }

    static ArrayList<ArrayList<Integer>> subsetIteration(int[] array){
        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num:array){
            int size=outer.size();
            for (int i = 0; i < size; i++) {
                ArrayList<Integer> inner = new ArrayList<>(outer.get(i));
                inner.add(num);
                outer.add(inner);
            }
        }
        return outer;
    }
}