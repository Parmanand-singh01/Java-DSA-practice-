class Solution {
    public boolean isIsomorphic(String s, String t) {
        int arr[]=new int[256];
        int brr[]=new int[256];
        int n=s.length(),m=t.length();
        
        if(n!=m)return false;
        for(int i=0;i<n;i++){
            if(arr[s.charAt(i)]!=brr[t.charAt(i)]){
                return false;
            }
            arr[s.charAt(i)]=i+1;
            brr[t.charAt(i)]=i+1;
        }
        return true;
    }
}
