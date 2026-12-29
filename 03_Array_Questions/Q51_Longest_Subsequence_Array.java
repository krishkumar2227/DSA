import java.util.HashSet;

public class Q51_Longest_Subsequence_Array{
  public static int longestConsecutive(int[] nums) {
       int n = nums.length;
       if(n==0){
        return 0;
       }
       HashSet<Integer> ans=new HashSet<>();
       int longest=1;
       for(int i=0;i<n;i++){
          ans.add(nums[i]);
       }
       for(int it:ans){
         if(!ans.contains(it-1)){
            int count=1;
            int x = it;
            while(ans.contains(x+1)){
                x=x+1;
                count++;
            }
            longest=Math.max(longest,count);
          }
       }
    return longest;
    }
  public static void main(String[] args) {
    int[] nums={100,100,101,102,1,2,3,6,7,8,4};
    int ans=longestConsecutive(nums);
    System.out.println(ans);
  }
}