import java.util.HashMap;
import java.util.Map;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>lastseen= new HashMap<>();
        int maxlength=0;
        int L=0;
        for(int R=0;R<s.length();R++){
            char current=s.charAt(R);
            if(lastseen.containsKey(current)&&lastseen.get(current)>=L){
                L=lastseen.get(current)+1;
         
            }
            lastseen.put(current,R);
            maxlength=Math.max(maxlength,R-L+1);
        }
        return maxlength;
    }
}