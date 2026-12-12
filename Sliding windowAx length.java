class Solution {
    public int maxLength(int[] nums) {
        int n=nums.length;
        int maxprod=-1,maxlen=-1;
        for(int i=0;i<n;i++){
            int product=1;
            long g=0;
            long l=1;
            for(int j=i;j<n;j++){
             g=gcd(g,nums[j]);
    l=l/gcd(l,nums[j])*nums[j];
                product*=nums[j];
                if(product==g*l){
maxlen=Math.max(maxlen,j-i+1);
                }
            }
        }
        return maxlen;
    }
    static long gcd(long a, long b){
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
