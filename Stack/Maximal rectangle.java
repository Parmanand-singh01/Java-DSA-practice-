class Solution {
    public int maximalRectangle(char[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;
        int height[]=new int[c];
        int max=-1;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(matrix[i][j]=='0'){
                    height[j]=0;
                }else height[j]++;
            }
            max=Math.max(max,largestRectangleArea(height));
        }
        return max;
    }
    public int largestRectangleArea(int[] height) {
        int n=height.length;
        int nse[]=new int[n];
        int pse[]=new int[n];
    Stack<Integer> st=new Stack<>();
        //next smaller element bhara
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&height[i]<height[st.peek()]){
                nse[st.pop()]=i;
            }
            st.push(i);
        }
        //stack khali kiya jo bhach gya to nse me n dal diya uss jagah
        while(!st.isEmpty()){
            nse[st.pop()]=n;
        }
        // previous smaller bhara
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()&&height[i]<height[st.peek()]){
                pse[st.pop()]=i;
            }
            st.push(i);
        }
        // jo bhach gya stack khali kiya aur nse me uss jagah -1 
        while(!st.isEmpty()){
            pse[st.pop()]=-1;
        }
        // max rectangle nikala
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,height[i]*(nse[i]-pse[i]-1));
        }
        return max;
    }
}
