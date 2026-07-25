class Solution {
    public int maxProduct(int n) {
        String s = Integer.toString(n);
        int res=0;
        int n1;
        int n2;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
             n1=c-'0';
            for(int j=i+1;j<s.length();j++){
                char c1=s.charAt(j);
                n2=c1-'0';
                int m=n1*n2;
                res=Math.max(res,m);
            }
        }
        return res;
    }
}