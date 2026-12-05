class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int result=0;
        for(String s: operations){
            if(s.equals("+")){
                int a = st.pop();
                int b= st.pop();
                int sum = a+b;
                st.push(b);
                st.push(a);
                st.push(sum);
            }
            else if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                st.push(2*st.peek());
            }
            else{
                st.push(Integer.parseInt(s));
            }
        }
        while(st.size()!=0){
            result+=st.pop();
        }
        return result;














    }
}