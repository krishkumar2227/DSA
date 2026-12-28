import java.util.ArrayDeque;
import java.util.Deque;

public class Q04_Reverse_A_Stack {
    public boolean isBalanced(String s) {
        Deque<Character>st=new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch=='{' || ch =='(' || ch =='['){
                st.push(ch);
            }else{
                if(st.isEmpty()){
                    return false;
                }
                if(ch ==')' && st.peek()!='('){
                    return false;
                }else if(ch=='}' && st.peek()!='{'){
                    return false;
                }else if(ch==']' && st.peek()!='['){
                    return false;
                }else{
                    st.pop();
                }
            }
        }
        if(st.isEmpty()){
            return true;
        }
    return false;
    }
}

