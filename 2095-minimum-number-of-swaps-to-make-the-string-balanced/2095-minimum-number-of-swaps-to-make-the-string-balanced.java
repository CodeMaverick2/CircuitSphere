class Solution {
    public int minSwaps(String s) {
        Stack<Character> st = new Stack<>(); 
        for(char i:s.toCharArray()){
            if (i=='['){
                st.push(i);
            }else if(!st.isEmpty() && st.peek()=='['){
                st.pop(); 
            }else{
                st.push(i);
            }
        }
        return (int)Math.ceil((st.size()/2) /2.0);
    }
}