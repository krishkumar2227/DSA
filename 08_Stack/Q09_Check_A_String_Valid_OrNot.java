import java.util.*;

public class Q09_Check_A_String_Valid_OrNot {
  public static boolean checkStringValidNot(String s){
    Deque<Character> st=new ArrayDeque<>();
    for(char ch:s.toCharArray()){
      if(ch=='a' || ch == 'b'){
        st.push(ch);
      }else{
        if(st.size()<2){
          return false;
        }
        if(st.peek() !='b'){
          return false;
        }
        st.pop();
        if(st.peek() !='a'){
          return false;
        }
        st.pop();
      }
    }
    if(st.isEmpty()){
      return true;
    }
  return false;
  }
  public static void main(String[] args) {
    String s = "abcabc";
    boolean ans=checkStringValidNot(s);
    System.out.println(ans);
  }
}
