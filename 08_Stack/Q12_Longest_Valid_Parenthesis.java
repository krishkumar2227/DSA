import java.util.ArrayDeque;
import java.util.Deque;

public class Q12_Longest_Valid_Parenthesis {
   public int longestValidParentheses(String s) {
        int n = s.length();
        int maxLen=0;
        Deque<Integer> st=new ArrayDeque<>();
        st.push(-1);
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                }else{
                   int currLen=i-st.peek();
                    maxLen=Math.max(maxLen,currLen);
                }
            }
        }
    return maxLen;
  }
}
