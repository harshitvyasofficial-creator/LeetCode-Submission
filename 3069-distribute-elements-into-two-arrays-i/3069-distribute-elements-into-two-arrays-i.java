class Solution {
    public int[] resultArray(int[] nums) {
        int arr[] = new int[nums.length];
        Stack<Integer> s1 = new Stack<>();
        s1.push(nums[0]);
        Stack<Integer> s2 = new Stack<>();
        s2.push(nums[1]);
        int x = 2;
        while(x < nums.length){
            if(s1.peek() > s2.peek()){
                s1.push(nums[x]); 
            }else{
                s2.push(nums[x]); 
            }
            x++;
        }

        while(!s2.isEmpty()){
            arr[s2.size()+s1.size()-1] = s2.pop();
        }
        while(!s1.isEmpty()){
            arr[s1.size()-1] = s1.pop();
        }
        
        return arr;
       
    }
}