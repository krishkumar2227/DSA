import java.util.*;
public class Q07_Check_Stack_Is_Sorted_Or_Not {
  public static boolean checkSortedOrNot(Deque<Integer> st){
    if(st.size()<=1){
      return true;
    }
    int prevElement=st.peek();
    st.pop();
    int currElement=st.peek();

    boolean minAns=(prevElement<=currElement);
    boolean recursionAns=checkSortedOrNot(st);

    st.push(prevElement);
    boolean finalAns=minAns && recursionAns;
    return finalAns;
  }
  public static void main(String[] args) {
    Deque<Integer> st=new ArrayDeque<>();
    st.push(40);
    st.push(30);
    st.push(20);
    st.push(10);

    System.out.println(checkSortedOrNot(st));

  }
}
