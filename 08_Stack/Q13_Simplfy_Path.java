import java.util.ArrayDeque;
import java.util.Deque;

public class Q13_Simplfy_Path {
   public String simplifyPath(String path) {
        Deque<String> st=new ArrayDeque<>();
        StringBuilder str=new StringBuilder();
        String[] parts=path.split("/");
        
        for(String part:parts){
            if(part.isEmpty()){
                continue;
            }
            if(part.equals(".")){
                continue;
            }
            if(part.equals("..") && st.isEmpty()){
                continue;
            }
            if(part.equals("..") && !st.isEmpty()){
                st.pop();
            }else{
                st.push(part);
            }
        }
        if(st.isEmpty()){
            return "/";
        }else{
            
            while(!st.isEmpty()){
                str.append("/");
                str.append(st.removeLast());
            }
        }
    return str.toString();
    }
}
