import java.util.*;

public class Q08_Insert_Element_In_Sorted_Stack {
  public static void insertElementSorted(Deque<Integer> st,int x){
    if(st.isEmpty()){
      st.push(x);
      return;
    }
    int topValue=st.peek();
    if(topValue<x){
      st.pop();
      insertElementSorted(st, x);
      st.push(topValue);
    }else{
      st.push(x);
      return;
    }
  }
  public static void main(String[] args) {
    Deque<Integer> st=new ArrayDeque<>();
    st.push(10);
    st.push(20);
    st.push(40);
    st.push(50);
    
    int x = 30;
    insertElementSorted(st, x);
  }
}
