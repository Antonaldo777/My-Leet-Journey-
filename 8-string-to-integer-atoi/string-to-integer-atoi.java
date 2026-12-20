class Solution {
    public int myAtoi(String s) {
        int i=0;
        int n=s.length();
        while(i<n && s.charAt(i) == ' ')
        {
            i++;
        }
        if(i==n){
            return 0;
        }
        int sig=1;
        if(s.charAt(i)=='-'){
            sig=-1;
            i++;
        }else if(s.charAt(i)=='+'){
            i++;
        }
        int r=0;
        while(i<n && Character.isDigit(s.charAt(i)))
        {
            int d=s.charAt(i)-'0';
            if(r>(Integer.MAX_VALUE-d)/10){
                return(sig==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
            }
            r=r*10+d;
            i++;
        }
        return sig*r;
    }
}