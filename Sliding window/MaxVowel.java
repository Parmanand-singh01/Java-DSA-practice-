class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        int max=0;
        for(int i=0;i<=n-k;i++){
            int count=0;
            for(int j=i;j<i+k;j++){
                if("aeiou".contains(s.charAt(j)+"")){
                    count++;
                }
            }
            max=Math.max(max,count);
        }
        return max;
    }
}
