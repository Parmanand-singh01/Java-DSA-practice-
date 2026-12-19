class Solution {
    public int myAtoi(String s) {
        
        char []c=new char[s.length()];
        int j=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='+' || s.charAt(i)=='-'){
                c[j++]=s.charAt(i);}
         else if(Character.isDigit(s.charAt(i)) && s.charAt(i)!=0){
                c[j++]=s.charAt(i);
            } else break;
        
        }
        String str=new String(c,0,j);
        int a=Integer.parseInt(str);
        return a;
    }
}
