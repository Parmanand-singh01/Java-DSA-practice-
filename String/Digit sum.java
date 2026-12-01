class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            String p="";
            for(int i=0;i<s.length();i+=k){
                int sum=0;
                for(int j=i;j<Math.min(s.length(),i+k);j++){
                sum+=s.charAt(j)-'0';
                }
            p+=String.valueOf(sum);
            }
            s=p;
        }
        return s;
    }
}
