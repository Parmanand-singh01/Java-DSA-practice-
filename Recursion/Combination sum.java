class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
    fun(candidates,0,ans,temp,target);
        return ans;
    }
    static void fun(int nums[],int index,List<List<Integer>>ans,List<Integer>temp,int target){
        
            int sum=0;
    for(int i=0;i<temp.size();i++){
        sum+=temp.get(i);
    }
        if(sum==target){
     ans.add(new ArrayList<>(temp));
            return;
        }
    if(sum>target||index==nums.length){
      return;
    }

        // not pick
    fun(nums,index+1,ans,temp,target);
        // pick
        temp.add(nums[index]);
    fun(nums,index,ans,temp,target);
        temp.remove(temp.size()-1);
    }
}
