class Solution {
    public int calPoints(String[] arr) {
        int sum = 0;
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i < arr.length; i++){
            if(arr[i].equals("D")){
                st.push(2*st.peek());
            }else if(arr[i].equals("C")){
                st.pop();
            }else if(arr[i].equals("+")){
                int x = st.peek();
                st.pop();
                int y = st.peek();
                st.push(x);
                st.push(x+y);
            }else{
                st.push(Integer.parseInt(arr[i]));
            }
        }

        while(!st.isEmpty()){
            sum += st.pop();
        }

        return sum;
    }
}