class Solution {
    public int firstMatchingIndex(String s) {
        int st=0,ed=s.length()-1;
        while(st<=ed){
            if(s.charAt(st)==s.charAt(ed)){
                return st;
        }
        st++;
        ed--;
    }
        return -1;
    }
}
