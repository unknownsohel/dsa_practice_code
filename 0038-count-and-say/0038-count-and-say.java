class Solution {
    public String countAndSay(int n) {
        return fun(n);
    }

    String fun(int n){
        if(n==1){
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        String s = fun(n-1);
        int j=0;
        for(int i=1;i<=s.length();i++){
            if(i==s.length() ||s.charAt(i)!=s.charAt(j)){
                sb.append(i-j);
                sb.append(s.charAt(j));
                j=i;
            }
        }
        return sb.toString();
    }
}