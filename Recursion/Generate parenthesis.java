class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list=new ArrayList<>();
        fun(list,0,0,n,"");
        return list;
    }
static void fun(List<String> list,int l,int r,int n,String s){
    if(l+r==2*n){
        list.add(s);
        return;
    }
    
    if(l<n){
        fun(list,l+1,r,n,s+"(");
    }
    if(r<l)
    fun(list,l,r+1,n,s+")");

    }
}
