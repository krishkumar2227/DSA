import java.util.*;

public class Q02_Middle_Element_Of_Stack {
  public static void  printMiddleElementStack(Deque<Integer> st, int size,int count){
     if(count==size/2){
      int middleElement=st.peek();
      System.out.println(middleElement);
      return;
     }
     st.pop();
     count++;
     printMiddleElementStack(st, size, count);
  }
  public static void main(String[] args) {
    Deque<Integer> st=new ArrayDeque<>();

    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);
    
    int count=0;
    int size=st.size();
    printMiddleElementStack(st,size,count);
  }
}
