import java.util.*;

public class Q03_Insert_At_Bottom {
  public static void bottom(Deque<Integer> st,int x,int value){
    if(st.isEmpty()){
      st.push(value);
      return;
    }
    int topValue=st.peek();
    st.pop();

    bottom(st, x, value);
    st.push(topValue);
  }
  public static Deque<Integer> insertAtBottom(Deque<Integer>st,int x){
     int value=x;
     bottom(st,x,value);
     return st;
  }
  public static void main(String[] args) {
    Deque<Integer> st=new ArrayDeque<>();
    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    int x=4;
    insertAtBottom(st,x);
    System.out.println(st.size());
  }
}
