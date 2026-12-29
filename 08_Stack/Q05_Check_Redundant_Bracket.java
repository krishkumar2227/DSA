import java.util.*;

public class Q05_Check_Redundant_Bracket{
  public boolean checkRedundancy(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char ch:s.toCharArray()){
            if(ch =='('){
                st.push(ch);
            }else if(ch =='+' || ch =='-' || ch =='*' || ch =='/'){
                st.push(ch);
            }else if(ch==')'){
                boolean operatorFound=false;
                while(!st.isEmpty()){
                    char temp=st.peek();
                    if(temp =='+' || temp =='-' || temp =='*' || temp =='/'){
                        operatorFound=true;
                    }
                    if(ch ==')' && temp=='('){
                        st.pop();
                        break;
                    }
                    st.pop();
                }
                if(operatorFound==false){
                    return true;
                }
            }
        }
    return false;
    }
}