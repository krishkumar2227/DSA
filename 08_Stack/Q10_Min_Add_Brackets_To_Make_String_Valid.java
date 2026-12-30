public class Q10_Min_Add_Brackets_To_Make_String_Valid {
  /*
  public static int minAddBracket(String s){

    //Here,Time Complexity(O(n)) and Space Complexity(O(n))=> so we optimize the space..

     Deque<Character> st=new ArrayDeque<>();
     int addition=0;

     for(char ch:s.toCharArray()){
        if(ch=='('){
          st.push(ch);
        }else{
           if(st.isEmpty()){
              addition++;
           }else{
              st.pop();
            }
        }
     }
     int finalAns=addition+st.size();
     return finalAns;
  }
  */
  public static int minAddBracket(String s){
    int open=0;
    int addition=0;

    for(char ch:s.toCharArray()){
      if(ch=='('){
        open++;
      }else{
        if(open>0){
          open--;
        }else{
          addition++;
        }
      }
    }
    int finalAns=open+addition;
    return finalAns;
  }
  public static void main(String[] args) {
    String s = "())))()";
    int ans=minAddBracket(s);
    System.out.println(ans);
  }
}
